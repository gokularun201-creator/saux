package com.wangzan101.mika.settings;

import com.wangzan101.mika.core.model.ListedModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReasoningOptions.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/settings/ReasoningOptions;", "", "levels", "", "", "fromProvider", "", "<init>", "(Ljava/util/List;Z)V", "getLevels", "()Ljava/util/List;", "getFromProvider", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ReasoningOptions {
    private static final String OFF = "none";
    private final boolean fromProvider;
    private final List<String> levels;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final List<String> manualLevels = CollectionsKt.listOf((Object[]) new String[]{"none", "minimal", "low", "medium", "high", "xhigh", "max"});

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ReasoningOptions copy$default(ReasoningOptions reasoningOptions, List list, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            list = reasoningOptions.levels;
        }
        if ((i & 2) != 0) {
            z = reasoningOptions.fromProvider;
        }
        return reasoningOptions.copy(list, z);
    }

    public final List<String> component1() {
        return this.levels;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getFromProvider() {
        return this.fromProvider;
    }

    public final ReasoningOptions copy(List<String> levels, boolean fromProvider) {
        Intrinsics.checkNotNullParameter(levels, "levels");
        return new ReasoningOptions(levels, fromProvider);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReasoningOptions)) {
            return false;
        }
        ReasoningOptions reasoningOptions = (ReasoningOptions) other;
        return Intrinsics.areEqual(this.levels, reasoningOptions.levels) && this.fromProvider == reasoningOptions.fromProvider;
    }

    public int hashCode() {
        return (this.levels.hashCode() * 31) + Boolean.hashCode(this.fromProvider);
    }

    public String toString() {
        return "ReasoningOptions(levels=" + this.levels + ", fromProvider=" + this.fromProvider + ")";
    }

    /* JADX INFO: compiled from: ReasoningOptions.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fJ,\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/wangzan101/mika/settings/ReasoningOptions$Companion;", "", "<init>", "()V", "manualLevels", "", "", "of", "Lcom/wangzan101/mika/settings/ReasoningOptions;", "config", "Lcom/wangzan101/mika/settings/ProviderConfig;", "listed", "Lcom/wangzan101/mika/core/model/ListedModel;", "withDocumentedOff", "levels", "OFF", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: ReasoningOptions.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ProviderConfig.Kind.values().length];
                try {
                    iArr[ProviderConfig.Kind.OpenAiResponses.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ProviderConfig.Kind.ChatGpt.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ProviderConfig.Kind.Xai.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[ProviderConfig.Kind.OpenAiCompat.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[ProviderConfig.Kind.Anthropic.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[ProviderConfig.Kind.Gemini.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ReasoningOptions of(ProviderConfig config, ListedModel listed) {
            List<String> reasoningLevels;
            ArrayList reasoningEfforts;
            Intrinsics.checkNotNullParameter(config, "config");
            if (listed != null && (reasoningEfforts = listed.getReasoningEfforts()) != null) {
                if (config.getKind() == ProviderConfig.Kind.ChatGpt) {
                    List list = ReasoningOptions.manualLevels;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : reasoningEfforts) {
                        if (list.contains((String) obj)) {
                            arrayList.add(obj);
                        }
                    }
                    reasoningEfforts = arrayList;
                }
                return new ReasoningOptions(ReasoningOptions.INSTANCE.withDocumentedOff(config, listed, reasoningEfforts), true);
            }
            if (listed != null ? Intrinsics.areEqual((Object) listed.getReasoning(), (Object) false) : false) {
                return new ReasoningOptions(CollectionsKt.emptyList(), true);
            }
            switch (WhenMappings.$EnumSwitchMapping$0[ProviderStore.INSTANCE.adapterFor$app_release(config, listed != null ? listed.getEndpoint() : null).getFirst().ordinal()]) {
                case 1:
                case 2:
                case 3:
                    return new ReasoningOptions(ReasoningOptions.manualLevels, false);
                case 4:
                    ProviderPreset providerPresetForBaseUrl = ProviderPresets.INSTANCE.forBaseUrl(config.getBaseUrl());
                    if (providerPresetForBaseUrl != null && (reasoningLevels = providerPresetForBaseUrl.getReasoningLevels()) != null) {
                        List<String> list2 = reasoningLevels.isEmpty() ? null : reasoningLevels;
                        if (list2 != null) {
                            return new ReasoningOptions(list2, false);
                        }
                    }
                    return new ReasoningOptions(ReasoningOptions.manualLevels, false);
                case 5:
                case 6:
                    return null;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }

        private final List<String> withDocumentedOff(ProviderConfig config, ListedModel listed, List<String> levels) {
            if (levels.isEmpty() || levels.contains("none") || ProviderStore.INSTANCE.adapterFor$app_release(config, listed.getEndpoint()).getFirst() != ProviderConfig.Kind.OpenAiCompat) {
                return levels;
            }
            ProviderPreset providerPresetForBaseUrl = ProviderPresets.INSTANCE.forBaseUrl(config.getBaseUrl());
            List<String> reasoningLevels = providerPresetForBaseUrl != null ? providerPresetForBaseUrl.getReasoningLevels() : null;
            if (reasoningLevels == null) {
                reasoningLevels = CollectionsKt.emptyList();
            }
            return reasoningLevels.contains("none") ? CollectionsKt.plus((Collection) CollectionsKt.listOf("none"), (Iterable) levels) : levels;
        }
    }

    public ReasoningOptions(List<String> levels, boolean z) {
        Intrinsics.checkNotNullParameter(levels, "levels");
        this.levels = levels;
        this.fromProvider = z;
    }

    public final boolean getFromProvider() {
        return this.fromProvider;
    }

    public final List<String> getLevels() {
        return this.levels;
    }
}
