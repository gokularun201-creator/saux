package com.wangzan101.mika.settings;

import com.wangzan101.mika.core.model.Capabilities;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModelOptions.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b(\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\f\u001a\u00020\u0007\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0007HÆ\u0003J\t\u0010%\u001a\u00020\u0007HÆ\u0003J\t\u0010&\u001a\u00020\u0007HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\u0010\u0010(\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u001aJ\t\u0010)\u001a\u00020\u0007HÆ\u0003J\u0010\u0010*\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u001aJl\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010,J\u0013\u0010-\u001a\u00020\u00072\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u000200HÖ\u0001J\t\u00101\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0015\u0010\r\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u001d\u0010\u001aR\u0011\u0010\u001e\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0015R\u0011\u0010 \u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b!\u0010\u0015¨\u00062"}, d2 = {"Lcom/wangzan101/mika/settings/ModelOption;", "", "id", "", "capabilities", "Lcom/wangzan101/mika/core/model/Capabilities;", "toolCallsKnown", "", "visionKnown", "contextKnown", "displayName", "chat", "typed", "visionByUser", "<init>", "(Ljava/lang/String;Lcom/wangzan101/mika/core/model/Capabilities;ZZZLjava/lang/String;Ljava/lang/Boolean;ZLjava/lang/Boolean;)V", "getId", "()Ljava/lang/String;", "getCapabilities", "()Lcom/wangzan101/mika/core/model/Capabilities;", "getToolCallsKnown", "()Z", "getVisionKnown", "getContextKnown", "getDisplayName", "getChat", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getTyped", "getVisionByUser", "canBeMain", "getCanBeMain", "canSee", "getCanSee", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Lcom/wangzan101/mika/core/model/Capabilities;ZZZLjava/lang/String;Ljava/lang/Boolean;ZLjava/lang/Boolean;)Lcom/wangzan101/mika/settings/ModelOption;", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ModelOption {
    public static final int $stable = 8;
    private final Capabilities capabilities;
    private final Boolean chat;
    private final boolean contextKnown;
    private final String displayName;
    private final String id;
    private final boolean toolCallsKnown;
    private final boolean typed;
    private final Boolean visionByUser;
    private final boolean visionKnown;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Capabilities getCapabilities() {
        return this.capabilities;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getToolCallsKnown() {
        return this.toolCallsKnown;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getVisionKnown() {
        return this.visionKnown;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getContextKnown() {
        return this.contextKnown;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getChat() {
        return this.chat;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getTyped() {
        return this.typed;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Boolean getVisionByUser() {
        return this.visionByUser;
    }

    public final ModelOption copy(String id, Capabilities capabilities, boolean toolCallsKnown, boolean visionKnown, boolean contextKnown, String displayName, Boolean chat, boolean typed, Boolean visionByUser) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(capabilities, "capabilities");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        return new ModelOption(id, capabilities, toolCallsKnown, visionKnown, contextKnown, displayName, chat, typed, visionByUser);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModelOption)) {
            return false;
        }
        ModelOption modelOption = (ModelOption) other;
        return Intrinsics.areEqual(this.id, modelOption.id) && Intrinsics.areEqual(this.capabilities, modelOption.capabilities) && this.toolCallsKnown == modelOption.toolCallsKnown && this.visionKnown == modelOption.visionKnown && this.contextKnown == modelOption.contextKnown && Intrinsics.areEqual(this.displayName, modelOption.displayName) && Intrinsics.areEqual(this.chat, modelOption.chat) && this.typed == modelOption.typed && Intrinsics.areEqual(this.visionByUser, modelOption.visionByUser);
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.id.hashCode() * 31) + this.capabilities.hashCode()) * 31) + Boolean.hashCode(this.toolCallsKnown)) * 31) + Boolean.hashCode(this.visionKnown)) * 31) + Boolean.hashCode(this.contextKnown)) * 31) + this.displayName.hashCode()) * 31;
        Boolean bool = this.chat;
        int iHashCode2 = (((iHashCode + (bool == null ? 0 : bool.hashCode())) * 31) + Boolean.hashCode(this.typed)) * 31;
        Boolean bool2 = this.visionByUser;
        return iHashCode2 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public String toString() {
        return "ModelOption(id=" + this.id + ", capabilities=" + this.capabilities + ", toolCallsKnown=" + this.toolCallsKnown + ", visionKnown=" + this.visionKnown + ", contextKnown=" + this.contextKnown + ", displayName=" + this.displayName + ", chat=" + this.chat + ", typed=" + this.typed + ", visionByUser=" + this.visionByUser + ")";
    }

    public ModelOption(String id, Capabilities capabilities, boolean z, boolean z2, boolean z3, String displayName, Boolean bool, boolean z4, Boolean bool2) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(capabilities, "capabilities");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        this.id = id;
        this.capabilities = capabilities;
        this.toolCallsKnown = z;
        this.visionKnown = z2;
        this.contextKnown = z3;
        this.displayName = displayName;
        this.chat = bool;
        this.typed = z4;
        this.visionByUser = bool2;
    }

    public final String getId() {
        return this.id;
    }

    public final Capabilities getCapabilities() {
        return this.capabilities;
    }

    public final boolean getToolCallsKnown() {
        return this.toolCallsKnown;
    }

    public final boolean getVisionKnown() {
        return this.visionKnown;
    }

    public final boolean getContextKnown() {
        return this.contextKnown;
    }

    public /* synthetic */ ModelOption(String str, Capabilities capabilities, boolean z, boolean z2, boolean z3, String str2, Boolean bool, boolean z4, Boolean bool2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, capabilities, z, z2, z3, (i & 32) != 0 ? "" : str2, (i & 64) != 0 ? null : bool, (i & 128) != 0 ? false : z4, (i & 256) != 0 ? null : bool2);
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final Boolean getChat() {
        return this.chat;
    }

    public final boolean getTyped() {
        return this.typed;
    }

    public final Boolean getVisionByUser() {
        return this.visionByUser;
    }

    public final boolean getCanBeMain() {
        return this.capabilities.getToolCalls();
    }

    public final boolean getCanSee() {
        return this.capabilities.getVision();
    }
}
