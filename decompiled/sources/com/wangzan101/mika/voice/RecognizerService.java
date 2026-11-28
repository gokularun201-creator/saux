package com.wangzan101.mika.voice;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: SystemSpeech.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/voice/RecognizerService;", "", "component", "", AbstractCircuitBreaker.PROPERTY_NAME, "", "permission", "<init>", "(Ljava/lang/String;ZLjava/lang/String;)V", "getComponent", "()Ljava/lang/String;", "getOpen", "()Z", "getPermission", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RecognizerService {
    public static final int $stable = 0;
    private final String component;
    private final boolean open;
    private final String permission;

    public static /* synthetic */ RecognizerService copy$default(RecognizerService recognizerService, String str, boolean z, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = recognizerService.component;
        }
        if ((i & 2) != 0) {
            z = recognizerService.open;
        }
        if ((i & 4) != 0) {
            str2 = recognizerService.permission;
        }
        return recognizerService.copy(str, z, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getComponent() {
        return this.component;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getOpen() {
        return this.open;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPermission() {
        return this.permission;
    }

    public final RecognizerService copy(String component, boolean open, String permission) {
        Intrinsics.checkNotNullParameter(component, "component");
        return new RecognizerService(component, open, permission);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecognizerService)) {
            return false;
        }
        RecognizerService recognizerService = (RecognizerService) other;
        return Intrinsics.areEqual(this.component, recognizerService.component) && this.open == recognizerService.open && Intrinsics.areEqual(this.permission, recognizerService.permission);
    }

    public int hashCode() {
        int iHashCode = ((this.component.hashCode() * 31) + Boolean.hashCode(this.open)) * 31;
        String str = this.permission;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "RecognizerService(component=" + this.component + ", open=" + this.open + ", permission=" + this.permission + ")";
    }

    public RecognizerService(String component, boolean z, String str) {
        Intrinsics.checkNotNullParameter(component, "component");
        this.component = component;
        this.open = z;
        this.permission = str;
    }

    public final String getComponent() {
        return this.component;
    }

    public final boolean getOpen() {
        return this.open;
    }

    public final String getPermission() {
        return this.permission;
    }
}
