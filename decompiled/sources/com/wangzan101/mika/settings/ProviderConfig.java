package com.wangzan101.mika.settings;

import com.wangzan101.mika.core.model.Capabilities;
import com.wangzan101.mika.core.model.ModelProtocol;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProviderTypes.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001&BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\tHÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003JO\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f¨\u0006'"}, d2 = {"Lcom/wangzan101/mika/settings/ProviderConfig;", "", "id", "", "kind", "Lcom/wangzan101/mika/settings/ProviderConfig$Kind;", "baseUrl", ProviderStore.USE_MODEL, "capabilities", "Lcom/wangzan101/mika/core/model/Capabilities;", "name", "providerId", "<init>", "(Ljava/lang/String;Lcom/wangzan101/mika/settings/ProviderConfig$Kind;Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/model/Capabilities;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getKind", "()Lcom/wangzan101/mika/settings/ProviderConfig$Kind;", "getBaseUrl", "getModel", "getCapabilities", "()Lcom/wangzan101/mika/core/model/Capabilities;", "getName", "getProviderId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "Kind", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ProviderConfig {
    public static final int $stable = 8;
    private final String baseUrl;
    private final Capabilities capabilities;
    private final String id;
    private final Kind kind;
    private final String model;
    private final String name;
    private final String providerId;

    public static /* synthetic */ ProviderConfig copy$default(ProviderConfig providerConfig, String str, Kind kind, String str2, String str3, Capabilities capabilities, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = providerConfig.id;
        }
        if ((i & 2) != 0) {
            kind = providerConfig.kind;
        }
        Kind kind2 = kind;
        if ((i & 4) != 0) {
            str2 = providerConfig.baseUrl;
        }
        String str6 = str2;
        if ((i & 8) != 0) {
            str3 = providerConfig.model;
        }
        String str7 = str3;
        if ((i & 16) != 0) {
            capabilities = providerConfig.capabilities;
        }
        Capabilities capabilities2 = capabilities;
        if ((i & 32) != 0) {
            str4 = providerConfig.name;
        }
        String str8 = str4;
        if ((i & 64) != 0) {
            str5 = providerConfig.providerId;
        }
        return providerConfig.copy(str, kind2, str6, str7, capabilities2, str8, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Kind getKind() {
        return this.kind;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBaseUrl() {
        return this.baseUrl;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getModel() {
        return this.model;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Capabilities getCapabilities() {
        return this.capabilities;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getProviderId() {
        return this.providerId;
    }

    public final ProviderConfig copy(String id, Kind kind, String baseUrl, String model, Capabilities capabilities, String name, String providerId) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(capabilities, "capabilities");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        return new ProviderConfig(id, kind, baseUrl, model, capabilities, name, providerId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProviderConfig)) {
            return false;
        }
        ProviderConfig providerConfig = (ProviderConfig) other;
        return Intrinsics.areEqual(this.id, providerConfig.id) && this.kind == providerConfig.kind && Intrinsics.areEqual(this.baseUrl, providerConfig.baseUrl) && Intrinsics.areEqual(this.model, providerConfig.model) && Intrinsics.areEqual(this.capabilities, providerConfig.capabilities) && Intrinsics.areEqual(this.name, providerConfig.name) && Intrinsics.areEqual(this.providerId, providerConfig.providerId);
    }

    public int hashCode() {
        return (((((((((((this.id.hashCode() * 31) + this.kind.hashCode()) * 31) + this.baseUrl.hashCode()) * 31) + this.model.hashCode()) * 31) + this.capabilities.hashCode()) * 31) + this.name.hashCode()) * 31) + this.providerId.hashCode();
    }

    public String toString() {
        return "ProviderConfig(id=" + this.id + ", kind=" + this.kind + ", baseUrl=" + this.baseUrl + ", model=" + this.model + ", capabilities=" + this.capabilities + ", name=" + this.name + ", providerId=" + this.providerId + ")";
    }

    public ProviderConfig(String id, Kind kind, String baseUrl, String model, Capabilities capabilities, String name, String providerId) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(capabilities, "capabilities");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        this.id = id;
        this.kind = kind;
        this.baseUrl = baseUrl;
        this.model = model;
        this.capabilities = capabilities;
        this.name = name;
        this.providerId = providerId;
    }

    public /* synthetic */ ProviderConfig(String str, Kind kind, String str2, String str3, Capabilities capabilities, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, kind, str2, str3, capabilities, (i & 32) != 0 ? "" : str4, (i & 64) != 0 ? "" : str5);
    }

    public final String getId() {
        return this.id;
    }

    public final Kind getKind() {
        return this.kind;
    }

    public final String getBaseUrl() {
        return this.baseUrl;
    }

    public final String getModel() {
        return this.model;
    }

    public final Capabilities getCapabilities() {
        return this.capabilities;
    }

    public final String getName() {
        return this.name;
    }

    public final String getProviderId() {
        return this.providerId;
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 com.wangzan101.mika.settings.ProviderConfig$Kind, still in use, count: 1, list:
  (r0v0 com.wangzan101.mika.settings.ProviderConfig$Kind) from 0x0052: FILLED_NEW_ARRAY 
  (r0v0 com.wangzan101.mika.settings.ProviderConfig$Kind)
  (r1v1 com.wangzan101.mika.settings.ProviderConfig$Kind)
  (r2v2 com.wangzan101.mika.settings.ProviderConfig$Kind)
  (r3v2 com.wangzan101.mika.settings.ProviderConfig$Kind)
 A[WRAPPED] (LINE:61) elemType: com.wangzan101.mika.settings.ProviderConfig$Kind
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: ProviderTypes.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\n\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\rj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000f"}, d2 = {"Lcom/wangzan101/mika/settings/ProviderConfig$Kind;", "", "<init>", "(Ljava/lang/String;I)V", "OpenAiCompat", "Anthropic", "Gemini", "OpenAiResponses", "ChatGpt", "Xai", "protocol", "Lcom/wangzan101/mika/core/model/ModelProtocol;", "getProtocol", "()Lcom/wangzan101/mika/core/model/ModelProtocol;", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Kind {
        OpenAiCompat,
        Anthropic,
        Gemini,
        OpenAiResponses,
        ChatGpt,
        Xai;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final List<Kind> withApiKey = CollectionsKt.listOf((Object[]) new Kind[]{new Kind(), new Kind(), new Kind(), new Kind()});

        /* JADX INFO: compiled from: ProviderTypes.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[Kind.values().length];
                try {
                    iArr[Kind.OpenAiCompat.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Kind.Anthropic.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Kind.Gemini.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[Kind.OpenAiResponses.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[Kind.ChatGpt.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[Kind.Xai.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public static EnumEntries<Kind> getEntries() {
            return $ENTRIES;
        }

        private Kind() {
            super(str, i);
        }

        static {
        }

        public final ModelProtocol getProtocol() {
            switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
                case 1:
                    return ModelProtocol.ChatCompletions;
                case 2:
                    return ModelProtocol.Messages;
                case 3:
                    return ModelProtocol.GenerateContent;
                case 4:
                case 5:
                case 6:
                    return ModelProtocol.Responses;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }

        /* JADX INFO: compiled from: ProviderTypes.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/settings/ProviderConfig$Kind$Companion;", "", "<init>", "()V", "of", "Lcom/wangzan101/mika/settings/ProviderConfig$Kind;", "protocol", "Lcom/wangzan101/mika/core/model/ModelProtocol;", "withApiKey", "", "getWithApiKey", "()Ljava/util/List;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {

            /* JADX INFO: compiled from: ProviderTypes.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[ModelProtocol.values().length];
                    try {
                        iArr[ModelProtocol.ChatCompletions.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[ModelProtocol.Messages.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[ModelProtocol.GenerateContent.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[ModelProtocol.Responses.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final Kind of(ModelProtocol protocol) {
                Intrinsics.checkNotNullParameter(protocol, "protocol");
                int i = WhenMappings.$EnumSwitchMapping$0[protocol.ordinal()];
                if (i == 1) {
                    return Kind.OpenAiCompat;
                }
                if (i == 2) {
                    return Kind.Anthropic;
                }
                if (i == 3) {
                    return Kind.Gemini;
                }
                if (i != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                return Kind.OpenAiResponses;
            }

            public final List<Kind> getWithApiKey() {
                return Kind.withApiKey;
            }
        }

        public static Kind valueOf(String str) {
            return (Kind) Enum.valueOf(Kind.class, str);
        }

        public static Kind[] values() {
            return (Kind[]) $VALUES.clone();
        }
    }
}
