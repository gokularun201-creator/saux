package com.wangzan101.mika.settings.ui;

import com.wangzan101.mika.core.model.decision.DecisionConfig;
import com.wangzan101.mika.core.model.decision.DecisionProtocol;
import com.wangzan101.mika.settings.ProviderStore;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JevSettingsScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0012B'\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/settings/ui/JevPreset;", "", "endpoint", "", ProviderStore.USE_MODEL, "protocol", "Lcom/wangzan101/mika/core/model/decision/DecisionProtocol;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/model/decision/DecisionProtocol;)V", "getEndpoint", "()Ljava/lang/String;", "getModel", "getProtocol", "()Lcom/wangzan101/mika/core/model/decision/DecisionProtocol;", "Google", "TypeSafe", ProviderStore.OPENROUTER_NAME, "Custom", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum JevPreset {
    Google(DecisionConfig.GOOGLE_ENDPOINT, DecisionConfig.GOOGLE_MODEL, DecisionProtocol.Google),
    TypeSafe(DecisionConfig.TYPE_SAFE_ENDPOINT, DecisionConfig.TYPE_SAFE_MODEL, DecisionProtocol.SystemOne),
    OpenRouter(DecisionConfig.OPEN_ROUTER_ENDPOINT, DecisionConfig.OPEN_ROUTER_MODEL, DecisionProtocol.SystemOne),
    Custom(null, null, null);

    private final String endpoint;
    private final String model;
    private final DecisionProtocol protocol;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static EnumEntries<JevPreset> getEntries() {
        return $ENTRIES;
    }

    JevPreset(String str, String str2, DecisionProtocol decisionProtocol) {
        this.endpoint = str;
        this.model = str2;
        this.protocol = decisionProtocol;
    }

    public final String getEndpoint() {
        return this.endpoint;
    }

    public final String getModel() {
        return this.model;
    }

    public final DecisionProtocol getProtocol() {
        return this.protocol;
    }

    /* JADX INFO: compiled from: JevSettingsScreen.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/settings/ui/JevPreset$Companion;", "", "<init>", "()V", "of", "Lcom/wangzan101/mika/settings/ui/JevPreset;", "config", "Lcom/wangzan101/mika/core/model/decision/DecisionConfig;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final JevPreset of(DecisionConfig config) {
            JevPreset next;
            Intrinsics.checkNotNullParameter(config, "config");
            Iterator<JevPreset> it = JevPreset.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                JevPreset jevPreset = next;
                if (Intrinsics.areEqual(jevPreset.getEndpoint(), config.getEndpoint()) && Intrinsics.areEqual(jevPreset.getModel(), config.getModel())) {
                    break;
                }
            }
            JevPreset jevPreset2 = next;
            return jevPreset2 == null ? JevPreset.Custom : jevPreset2;
        }
    }
}
