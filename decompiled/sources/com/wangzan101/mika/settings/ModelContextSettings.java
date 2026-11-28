package com.wangzan101.mika.settings;

import com.wangzan101.mika.core.agent.ContextLimits;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProviderTypes.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0003J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ2\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00112\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u000b\u0010\tR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\f\u0010\t¨\u0006\u001c"}, d2 = {"Lcom/wangzan101/mika/settings/ModelContextSettings;", "", "windowTokens", "", "triggerTokens", "readTimeoutSeconds", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getWindowTokens", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTriggerTokens", "getReadTimeoutSeconds", "limits", "Lcom/wangzan101/mika/core/agent/ContextLimits;", "modelWindow", "validFor", "", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/wangzan101/mika/settings/ModelContextSettings;", "equals", "other", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ModelContextSettings {
    public static final int $stable = 0;
    private final Integer readTimeoutSeconds;
    private final Integer triggerTokens;
    private final Integer windowTokens;

    public ModelContextSettings() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ ModelContextSettings copy$default(ModelContextSettings modelContextSettings, Integer num, Integer num2, Integer num3, int i, Object obj) {
        if ((i & 1) != 0) {
            num = modelContextSettings.windowTokens;
        }
        if ((i & 2) != 0) {
            num2 = modelContextSettings.triggerTokens;
        }
        if ((i & 4) != 0) {
            num3 = modelContextSettings.readTimeoutSeconds;
        }
        return modelContextSettings.copy(num, num2, num3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getWindowTokens() {
        return this.windowTokens;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getTriggerTokens() {
        return this.triggerTokens;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getReadTimeoutSeconds() {
        return this.readTimeoutSeconds;
    }

    public final ModelContextSettings copy(Integer windowTokens, Integer triggerTokens, Integer readTimeoutSeconds) {
        return new ModelContextSettings(windowTokens, triggerTokens, readTimeoutSeconds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModelContextSettings)) {
            return false;
        }
        ModelContextSettings modelContextSettings = (ModelContextSettings) other;
        return Intrinsics.areEqual(this.windowTokens, modelContextSettings.windowTokens) && Intrinsics.areEqual(this.triggerTokens, modelContextSettings.triggerTokens) && Intrinsics.areEqual(this.readTimeoutSeconds, modelContextSettings.readTimeoutSeconds);
    }

    public int hashCode() {
        Integer num = this.windowTokens;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.triggerTokens;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.readTimeoutSeconds;
        return iHashCode2 + (num3 != null ? num3.hashCode() : 0);
    }

    public String toString() {
        return "ModelContextSettings(windowTokens=" + this.windowTokens + ", triggerTokens=" + this.triggerTokens + ", readTimeoutSeconds=" + this.readTimeoutSeconds + ")";
    }

    public ModelContextSettings(Integer num, Integer num2, Integer num3) {
        this.windowTokens = num;
        this.triggerTokens = num2;
        this.readTimeoutSeconds = num3;
    }

    public /* synthetic */ ModelContextSettings(Integer num, Integer num2, Integer num3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2, (i & 4) != 0 ? null : num3);
    }

    public final Integer getReadTimeoutSeconds() {
        return this.readTimeoutSeconds;
    }

    public final Integer getTriggerTokens() {
        return this.triggerTokens;
    }

    public final Integer getWindowTokens() {
        return this.windowTokens;
    }

    public final ContextLimits limits(int modelWindow) {
        ContextLimits.Companion companion = ContextLimits.INSTANCE;
        Integer num = this.windowTokens;
        if (num != null) {
            modelWindow = num.intValue();
        }
        return companion.of(modelWindow, this.triggerTokens);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0027  */
    public final boolean validFor(int modelWindow) {
        Integer num = this.windowTokens;
        if (num == null || num.intValue() > 0) {
            Integer num2 = this.triggerTokens;
            if (num2 == null) {
                if (this.readTimeoutSeconds != null || ProviderTypesKt.getMODEL_READ_TIMEOUT_SECONDS().contains(this.readTimeoutSeconds.intValue())) {
                    return true;
                }
            } else if (num2.intValue() > 0) {
                Integer num3 = this.triggerTokens;
                int trigger = limits(modelWindow).getTrigger();
                if (num3 != null && num3.intValue() == trigger) {
                    if (this.readTimeoutSeconds != null) {
                    }
                    return true;
                }
            }
        }
        return false;
    }
}
