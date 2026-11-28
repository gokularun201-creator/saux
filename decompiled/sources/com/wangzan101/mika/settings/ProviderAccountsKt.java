package com.wangzan101.mika.settings;

import com.wangzan101.mika.core.model.ListedModel;
import com.wangzan101.mika.core.model.chatgpt.ChatGptAuth;
import com.wangzan101.mika.core.model.chatgpt.ChatGptSession;
import com.wangzan101.mika.core.model.chatgpt.ChatGptTokens;
import com.wangzan101.mika.core.model.oauth.AccountSession;
import com.wangzan101.mika.core.model.oauth.AccountTokens;
import com.wangzan101.mika.core.model.oauth.OpenRouterAuth;
import com.wangzan101.mika.core.model.oauth.XaiAuth;
import com.wangzan101.mika.voice.model.VoiceVendors;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: ProviderAccounts.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\u001a\u0014\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\f\u0010\u0005\u001a\u0004\u0018\u00010\u0006*\u00020\u0002\u001a \u0010\u0007\u001a\u00020\u0006*\u00020\u00022\u0006\u0010\b\u001a\u00020\u00012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u001a\u001a\u0010\f\u001a\u00020\r*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0086@¢\u0006\u0002\u0010\u000e\u001a\u0018\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0010*\u00020\u0002\u001a\u0012\u0010\u0011\u001a\u00020\u0012*\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0004\u001a\u001c\u0010\u0014\u001a\u00020\u0012*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0001H\u0000\u001a\u0014\u0010\u0015\u001a\u00020\u0016*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0000\u001a\u0014\u0010\u0017\u001a\u0004\u0018\u00010\u0018*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\f\u0010\u0019\u001a\u0004\u0018\u00010\u0006*\u00020\u0002\u001a \u0010\u001a\u001a\u00020\u0006*\u00020\u00022\u0006\u0010\b\u001a\u00020\u00182\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u001a\u0012\u0010\u001b\u001a\u00020\u0012*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\u001c\u0010\u001c\u001a\u00020\u0012*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0018H\u0000\u001a\f\u0010\u001d\u001a\u0004\u0018\u00010\u0006*\u00020\u0002\u001a \u0010\u001e\u001a\u00020\u0006*\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u001a\u0012\u0010 \u001a\u00020\u0012*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a$\u0010!\u001a\u00020\u0012*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\u0018H\u0000\u001a\u0014\u0010$\u001a\u00020%*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0000¨\u0006&"}, d2 = {"chatGptSession", "Lcom/wangzan101/mika/core/model/chatgpt/ChatGptSession;", "Lcom/wangzan101/mika/settings/ProviderStore;", "providerId", "", "chatGptProvider", "Lcom/wangzan101/mika/settings/Provider;", "connectChatGpt", "session", "models", "", "Lcom/wangzan101/mika/core/model/ListedModel;", "signOutChatGpt", "", "(Lcom/wangzan101/mika/settings/ProviderStore;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "chatGptRegistration", "Lkotlin/Pair;", "rememberChatGptClient", "", "clientId", "saveChatGptSession", "tokensFor", "Lcom/wangzan101/mika/core/model/chatgpt/ChatGptTokens;", "accountSession", "Lcom/wangzan101/mika/core/model/oauth/AccountSession;", "xaiProvider", "connectAccount", "signOutAccount", "saveAccount", "openRouterAccount", "connectOpenRouter", VoiceVendors.F_API_KEY, "signOutOpenRouter", "saveRefreshed", "before", "after", "accountTokensFor", "Lcom/wangzan101/mika/core/model/oauth/AccountTokens;", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ProviderAccountsKt {

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ProviderAccountsKt$signOutChatGpt$1, reason: invalid class name */
    /* JADX INFO: compiled from: ProviderAccounts.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.ProviderAccountsKt", f = "ProviderAccounts.kt", i = {0, 0, 0}, l = {40}, m = "signOutChatGpt", n = {"$this$signOutChatGpt", "providerId", "s"}, s = {"L$0", "L$1", "L$2"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ProviderAccountsKt.signOutChatGpt(null, null, this);
        }
    }

    public static final ChatGptSession chatGptSession(ProviderStore providerStore, String providerId) {
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        return ChatGptSession.INSTANCE.fromJson(ProviderKeysKt.providerKey(providerStore, providerId));
    }

    public static final Provider chatGptProvider(ProviderStore providerStore) {
        Object next;
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Iterator<T> it = providerStore.get_providers$app_release().getValue().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((Provider) next).getKind() == ProviderConfig.Kind.ChatGpt) {
                return (Provider) next;
            }
        }
        next = null;
        return (Provider) next;
    }

    public static final Provider connectChatGpt(ProviderStore providerStore, ChatGptSession session, List<ListedModel> models) {
        Provider providerConnect$default;
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(models, "models");
        synchronized (providerStore) {
            providerConnect$default = ProviderConnectionsKt.connect$default(providerStore, ProviderStore.CHATGPT_NAME, ProviderConfig.Kind.ChatGpt, "https://api.openai.com/v1", session.toJson(), models, null, null, null, null, false, 992, null);
        }
        return providerConnect$default;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object signOutChatGpt(ProviderStore providerStore, String str, Continuation<? super Boolean> continuation) {
        AnonymousClass1 anonymousClass1;
        ChatGptSession chatGptSession;
        Object objRevoke;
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        boolean z = true;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            chatGptSession = chatGptSession(providerStore, str);
            if (chatGptSession == null) {
                return Boxing.boxBoolean(true);
            }
            if (chatGptSession.getRefreshToken().length() != 0) {
                ChatGptAuth chatGptAuth = providerStore.getChatGptAuth();
                String clientId = chatGptSession.getClientId();
                String refreshToken = chatGptSession.getRefreshToken();
                anonymousClass1.L$0 = providerStore;
                anonymousClass1.L$1 = str;
                anonymousClass1.L$2 = chatGptSession;
                anonymousClass1.label = 1;
                objRevoke = chatGptAuth.revoke(clientId, refreshToken, anonymousClass1);
                if (objRevoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            saveChatGptSession(providerStore, str, chatGptSession.signedOut());
            return Boxing.boxBoolean(z);
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ChatGptSession chatGptSession2 = (ChatGptSession) anonymousClass1.L$2;
        str = (String) anonymousClass1.L$1;
        ProviderStore providerStore2 = (ProviderStore) anonymousClass1.L$0;
        ResultKt.throwOnFailure(obj);
        chatGptSession = chatGptSession2;
        providerStore = providerStore2;
        objRevoke = obj;
        if (!((Boolean) objRevoke).booleanValue()) {
            z = false;
        }
        saveChatGptSession(providerStore, str, chatGptSession.signedOut());
        return Boxing.boxBoolean(z);
    }

    public static final Pair<String, String> chatGptRegistration(ProviderStore providerStore) {
        Object objM9749constructorimpl;
        String content;
        String content2;
        JsonElement jsonElement;
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement2;
        JsonPrimitive jsonPrimitive2;
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        synchronized (providerStore) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(JsonElementKt.getJsonObject(providerStore.getJson().parseToJsonElement(FilesKt.readText$default(providerStore.getChatGptHostFile(), null, 1, null))));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = null;
            }
            JsonObject jsonObject = (JsonObject) objM9749constructorimpl;
            if (jsonObject == null || (jsonElement2 = (JsonElement) jsonObject.get((Object) "hostId")) == null || (jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement2)) == null || (content = jsonPrimitive2.getContent()) == null || StringsKt.isBlank(content)) {
                content = null;
            }
            if (jsonObject == null || (jsonElement = (JsonElement) jsonObject.get((Object) "clientId")) == null || (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement)) == null || (content2 = jsonPrimitive.getContent()) == null || StringsKt.isBlank(content2)) {
                content2 = null;
            }
            if (content != null) {
                return TuplesKt.to(content, content2);
            }
            String strNewHostId = ChatGptAuth.INSTANCE.newHostId();
            File chatGptHostFile = providerStore.getChatGptHostFile();
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, "hostId", strNewHostId);
            Unit unit = Unit.INSTANCE;
            ProviderPersistenceKt.writeAtomically(providerStore, chatGptHostFile, jsonObjectBuilder.build().toString());
            return TuplesKt.to(strNewHostId, null);
        }
    }

    public static final void rememberChatGptClient(ProviderStore providerStore, String clientId) {
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        synchronized (providerStore) {
            String first = chatGptRegistration(providerStore).getFirst();
            File chatGptHostFile = providerStore.getChatGptHostFile();
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, "hostId", first);
            JsonElementBuildersKt.put(jsonObjectBuilder, "clientId", clientId);
            Unit unit = Unit.INSTANCE;
            ProviderPersistenceKt.writeAtomically(providerStore, chatGptHostFile, jsonObjectBuilder.build().toString());
            Unit unit2 = Unit.INSTANCE;
        }
    }

    public static final void saveChatGptSession(ProviderStore providerStore, String providerId, ChatGptSession session) {
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(session, "session");
        synchronized (providerStore) {
            if (providerStore.provider(providerId) != null) {
                ProviderKeysKt.setKey(providerStore, providerId, session.toJson());
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public static final ChatGptTokens tokensFor(final ProviderStore providerStore, final String providerId) {
        ChatGptTokens chatGptTokens;
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        synchronized (providerStore.getChatGptTokens$app_release()) {
            Map<String, ChatGptTokens> chatGptTokens$app_release = providerStore.getChatGptTokens$app_release();
            ChatGptTokens chatGptTokens2 = chatGptTokens$app_release.get(providerId);
            if (chatGptTokens2 == null) {
                chatGptTokens2 = new ChatGptTokens(providerStore.getChatGptAuth(), new Function0() { // from class: com.wangzan101.mika.settings.ProviderAccountsKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ProviderAccountsKt.chatGptSession(providerStore, providerId);
                    }
                }, new Function1() { // from class: com.wangzan101.mika.settings.ProviderAccountsKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ProviderAccountsKt.tokensFor$lambda$13$lambda$12$lambda$11(providerStore, providerId, (ChatGptSession) obj);
                    }
                }, null, 0L, 24, null);
                chatGptTokens$app_release.put(providerId, chatGptTokens2);
            }
            chatGptTokens = chatGptTokens2;
        }
        return chatGptTokens;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit tokensFor$lambda$13$lambda$12$lambda$11(ProviderStore providerStore, String str, ChatGptSession it) {
        Intrinsics.checkNotNullParameter(it, "it");
        saveChatGptSession(providerStore, str, it);
        return Unit.INSTANCE;
    }

    public static final AccountSession accountSession(ProviderStore providerStore, String providerId) {
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        return AccountSession.INSTANCE.fromJson(ProviderKeysKt.providerKey(providerStore, providerId));
    }

    public static final Provider xaiProvider(ProviderStore providerStore) {
        Object next;
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Iterator<T> it = providerStore.get_providers$app_release().getValue().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((Provider) next).getKind() == ProviderConfig.Kind.Xai) {
                return (Provider) next;
            }
        }
        next = null;
        return (Provider) next;
    }

    public static final Provider connectAccount(ProviderStore providerStore, AccountSession session, List<ListedModel> models) {
        Object next;
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(models, "models");
        synchronized (providerStore) {
            if (Intrinsics.areEqual(session.getProvider(), XaiAuth.PROVIDER)) {
                Triple triple = new Triple(ProviderStore.XAI_NAME, ProviderConfig.Kind.Xai, XaiAuth.API_BASE);
                String str = (String) triple.component1();
                ProviderConfig.Kind kind = (ProviderConfig.Kind) triple.component2();
                String str2 = (String) triple.component3();
                Iterator<T> it = providerStore.get_providers$app_release().getValue().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (((Provider) next).getKind() != kind);
                Provider provider = (Provider) next;
                if (provider == null) {
                    return ProviderConnectionsKt.connect$default(providerStore, str, kind, str2, session.toJson(), models, null, null, null, null, false, 992, null);
                }
                Provider providerCopy = provider.copy((32015 & 1) != 0 ? provider.id : null, (32015 & 2) != 0 ? provider.name : str, (32015 & 4) != 0 ? provider.kind : null, (32015 & 8) != 0 ? provider.baseUrl : str2, (32015 & 16) != 0 ? provider.models : models, (32015 & 32) != 0 ? provider.sessionHeader : null, (32015 & 64) != 0 ? provider.verifiedModels : null, (32015 & 128) != 0 ? provider.typedModels : null, (32015 & 256) != 0 ? provider.signIn : null, (32015 & 512) != 0 ? provider.savedUntested : false, (32015 & 1024) != 0 ? provider.contextSettings : null, (32015 & 2048) != 0 ? provider.visionOverrides : null, (32015 & 4096) != 0 ? provider.dailyTokenBudget : null, (32015 & 8192) != 0 ? provider.serviceTiers : null, (32015 & 16384) != 0 ? provider.ttsModels : null);
                MutableStateFlow<List<Provider>> mutableStateFlow = providerStore.get_providers$app_release();
                List<Provider> value = providerStore.get_providers$app_release().getValue();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(value, 10));
                for (Provider provider2 : value) {
                    if (Intrinsics.areEqual(provider2.getId(), providerCopy.getId())) {
                        provider2 = providerCopy;
                    }
                    arrayList.add(provider2);
                }
                mutableStateFlow.setValue(arrayList);
                MutableStateFlow<List<ProviderConfig>> mutableStateFlow2 = providerStore.get_configs$app_release();
                List<ProviderConfig> value2 = providerStore.get_configs$app_release().getValue();
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(value2, 10));
                for (ProviderConfig providerConfigCopy$default : value2) {
                    if (Intrinsics.areEqual(providerConfigCopy$default.getProviderId(), providerCopy.getId())) {
                        providerConfigCopy$default = ProviderConfig.copy$default(providerConfigCopy$default, null, null, str2, null, null, str, null, 91, null);
                    }
                    arrayList2.add(providerConfigCopy$default);
                    arrayList2 = arrayList2;
                    str2 = str2;
                }
                mutableStateFlow2.setValue(arrayList2);
                ProviderKeysKt.setKey(providerStore, providerCopy.getId(), session.toJson());
                ProviderPersistenceKt.writeConfig(providerStore);
                return providerCopy;
            }
            throw new IllegalArgumentException("unknown account provider");
        }
    }

    public static final void signOutAccount(ProviderStore providerStore, String providerId) {
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        synchronized (providerStore) {
            AccountSession accountSession = accountSession(providerStore, providerId);
            if (accountSession == null) {
                return;
            }
            saveAccount(providerStore, providerId, accountSession.signedOut());
            Unit unit = Unit.INSTANCE;
        }
    }

    public static final void saveAccount(ProviderStore providerStore, String str, AccountSession session) {
        ArrayList arrayList;
        String providerId = str;
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(session, "session");
        synchronized (providerStore) {
            if (providerStore.provider(str) == null) {
                return;
            }
            ProviderKeysKt.setKey(providerStore, providerId, session.toJson());
            String apiBase = session.getApiBase();
            if (!StringsKt.isBlank(apiBase)) {
                Provider provider = providerStore.provider(str);
                if (!Intrinsics.areEqual(provider != null ? provider.getBaseUrl() : null, apiBase)) {
                    MutableStateFlow<List<Provider>> mutableStateFlow = providerStore.get_providers$app_release();
                    List<Provider> value = providerStore.get_providers$app_release().getValue();
                    ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(value, 10));
                    for (Provider providerCopy : value) {
                        if (Intrinsics.areEqual(providerCopy.getId(), providerId)) {
                            providerCopy = providerCopy.copy((32015 & 1) != 0 ? providerCopy.id : null, (32015 & 2) != 0 ? providerCopy.name : null, (32015 & 4) != 0 ? providerCopy.kind : null, (32015 & 8) != 0 ? providerCopy.baseUrl : apiBase, (32015 & 16) != 0 ? providerCopy.models : null, (32015 & 32) != 0 ? providerCopy.sessionHeader : null, (32015 & 64) != 0 ? providerCopy.verifiedModels : null, (32015 & 128) != 0 ? providerCopy.typedModels : null, (32015 & 256) != 0 ? providerCopy.signIn : null, (32015 & 512) != 0 ? providerCopy.savedUntested : false, (32015 & 1024) != 0 ? providerCopy.contextSettings : null, (32015 & 2048) != 0 ? providerCopy.visionOverrides : null, (32015 & 4096) != 0 ? providerCopy.dailyTokenBudget : null, (32015 & 8192) != 0 ? providerCopy.serviceTiers : null, (32015 & 16384) != 0 ? providerCopy.ttsModels : null);
                            arrayList = arrayList2;
                        } else {
                            arrayList = arrayList2;
                        }
                        arrayList.add(providerCopy);
                        mutableStateFlow = mutableStateFlow;
                        arrayList2 = arrayList;
                        providerId = str;
                    }
                    mutableStateFlow.setValue(arrayList2);
                    MutableStateFlow<List<ProviderConfig>> mutableStateFlow2 = providerStore.get_configs$app_release();
                    List<ProviderConfig> value2 = providerStore.get_configs$app_release().getValue();
                    ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(value2, 10));
                    for (ProviderConfig providerConfigCopy$default : value2) {
                        if (Intrinsics.areEqual(providerConfigCopy$default.getProviderId(), str)) {
                            providerConfigCopy$default = ProviderConfig.copy$default(providerConfigCopy$default, null, null, apiBase, null, null, null, null, 123, null);
                        }
                        arrayList3.add(providerConfigCopy$default);
                    }
                    mutableStateFlow2.setValue(arrayList3);
                    ProviderPersistenceKt.writeConfig(providerStore);
                }
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public static final Provider openRouterAccount(ProviderStore providerStore) {
        Object next;
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Iterator<T> it = providerStore.get_providers$app_release().getValue().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.areEqual(((Provider) next).getSignIn(), ProviderStore.OPENROUTER_SIGN_IN)) {
                return (Provider) next;
            }
        }
        next = null;
        return (Provider) next;
    }

    public static final Provider connectOpenRouter(ProviderStore providerStore, String apiKey, List<ListedModel> models) {
        Provider providerConnect$default;
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(models, "models");
        synchronized (providerStore) {
            providerConnect$default = ProviderConnectionsKt.connect$default(providerStore, ProviderStore.OPENROUTER_NAME, ProviderConfig.Kind.OpenAiCompat, OpenRouterAuth.API_BASE, apiKey, models, null, null, ProviderStore.OPENROUTER_SIGN_IN, null, false, 864, null);
        }
        return providerConnect$default;
    }

    public static final void signOutOpenRouter(ProviderStore providerStore, String providerId) {
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        synchronized (providerStore) {
            Provider provider = providerStore.provider(providerId);
            if (Intrinsics.areEqual(provider != null ? provider.getSignIn() : null, ProviderStore.OPENROUTER_SIGN_IN) && providerStore.getKeys$app_release().containsKey(providerId)) {
                ProviderKeysKt.setKey(providerStore, providerId, "");
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public static final void saveRefreshed(ProviderStore providerStore, String providerId, AccountSession before, AccountSession after) {
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(before, "before");
        Intrinsics.checkNotNullParameter(after, "after");
        synchronized (providerStore) {
            AccountSession accountSession = accountSession(providerStore, providerId);
            if (accountSession == null) {
                return;
            }
            if (Intrinsics.areEqual(accountSession.getRefreshToken(), before.getRefreshToken()) && Intrinsics.areEqual(accountSession.getAccessToken(), before.getAccessToken())) {
                saveAccount(providerStore, providerId, after);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public static final AccountTokens accountTokensFor(final ProviderStore providerStore, final String providerId) {
        AccountTokens accountTokens;
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        synchronized (providerStore.getAccountTokens$app_release()) {
            Map<String, AccountTokens> accountTokens$app_release = providerStore.getAccountTokens$app_release();
            AccountTokens accountTokens2 = accountTokens$app_release.get(providerId);
            if (accountTokens2 == null) {
                accountTokens2 = new AccountTokens(ProviderStore.XAI_ACCOUNT, new ProviderAccountsKt$accountTokensFor$1$1$1(providerStore, null), new Function0() { // from class: com.wangzan101.mika.settings.ProviderAccountsKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ProviderAccountsKt.accountSession(providerStore, providerId);
                    }
                }, new Function2() { // from class: com.wangzan101.mika.settings.ProviderAccountsKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ProviderAccountsKt.accountTokensFor$lambda$30$lambda$29$lambda$28(providerStore, providerId, (AccountSession) obj, (AccountSession) obj2);
                    }
                }, null, 0L, 48, null);
                accountTokens$app_release.put(providerId, accountTokens2);
            }
            accountTokens = accountTokens2;
        }
        return accountTokens;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit accountTokensFor$lambda$30$lambda$29$lambda$28(ProviderStore providerStore, String str, AccountSession before, AccountSession after) {
        Intrinsics.checkNotNullParameter(before, "before");
        Intrinsics.checkNotNullParameter(after, "after");
        saveRefreshed(providerStore, str, before, after);
        return Unit.INSTANCE;
    }
}
