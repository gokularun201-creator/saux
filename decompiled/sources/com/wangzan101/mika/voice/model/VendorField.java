package com.wangzan101.mika.voice.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VoiceVendors.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J7\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/wangzan101/mika/voice/model/VendorField;", "", "key", "", "secret", "", "optional", "choices", "", "<init>", "(Ljava/lang/String;ZZLjava/util/List;)V", "getKey", "()Ljava/lang/String;", "getSecret", "()Z", "getOptional", "getChoices", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class VendorField {
    public static final int $stable = 8;
    private final List<String> choices;
    private final String key;
    private final boolean optional;
    private final boolean secret;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VendorField copy$default(VendorField vendorField, String str, boolean z, boolean z2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = vendorField.key;
        }
        if ((i & 2) != 0) {
            z = vendorField.secret;
        }
        if ((i & 4) != 0) {
            z2 = vendorField.optional;
        }
        if ((i & 8) != 0) {
            list = vendorField.choices;
        }
        return vendorField.copy(str, z, z2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getSecret() {
        return this.secret;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getOptional() {
        return this.optional;
    }

    public final List<String> component4() {
        return this.choices;
    }

    public final VendorField copy(String key, boolean secret, boolean optional, List<String> choices) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(choices, "choices");
        return new VendorField(key, secret, optional, choices);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VendorField)) {
            return false;
        }
        VendorField vendorField = (VendorField) other;
        return Intrinsics.areEqual(this.key, vendorField.key) && this.secret == vendorField.secret && this.optional == vendorField.optional && Intrinsics.areEqual(this.choices, vendorField.choices);
    }

    public int hashCode() {
        return (((((this.key.hashCode() * 31) + Boolean.hashCode(this.secret)) * 31) + Boolean.hashCode(this.optional)) * 31) + this.choices.hashCode();
    }

    public String toString() {
        return "VendorField(key=" + this.key + ", secret=" + this.secret + ", optional=" + this.optional + ", choices=" + this.choices + ")";
    }

    public VendorField(String key, boolean z, boolean z2, List<String> choices) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(choices, "choices");
        this.key = key;
        this.secret = z;
        this.optional = z2;
        this.choices = choices;
    }

    public final String getKey() {
        return this.key;
    }

    public final boolean getSecret() {
        return this.secret;
    }

    public final boolean getOptional() {
        return this.optional;
    }

    public /* synthetic */ VendorField(String str, boolean z, boolean z2, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? true : z, (i & 4) != 0 ? false : z2, (i & 8) != 0 ? CollectionsKt.emptyList() : list);
    }

    public final List<String> getChoices() {
        return this.choices;
    }
}
