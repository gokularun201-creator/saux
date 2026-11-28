package com.wangzan101.mika.core.frontdesk;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeskPrompt.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/core/frontdesk/DeskPersona;", "", "assistant", "", "layer", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getAssistant", "()Ljava/lang/String;", "getLayer", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DeskPersona {
    private final String assistant;
    private final String layer;

    /* JADX WARN: Multi-variable type inference failed */
    public DeskPersona() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ DeskPersona copy$default(DeskPersona deskPersona, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = deskPersona.assistant;
        }
        if ((i & 2) != 0) {
            str2 = deskPersona.layer;
        }
        return deskPersona.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAssistant() {
        return this.assistant;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLayer() {
        return this.layer;
    }

    public final DeskPersona copy(String assistant, String layer) {
        Intrinsics.checkNotNullParameter(assistant, "assistant");
        return new DeskPersona(assistant, layer);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeskPersona)) {
            return false;
        }
        DeskPersona deskPersona = (DeskPersona) other;
        return Intrinsics.areEqual(this.assistant, deskPersona.assistant) && Intrinsics.areEqual(this.layer, deskPersona.layer);
    }

    public int hashCode() {
        int iHashCode = this.assistant.hashCode() * 31;
        String str = this.layer;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "DeskPersona(assistant=" + this.assistant + ", layer=" + this.layer + ")";
    }

    public DeskPersona(String assistant, String str) {
        Intrinsics.checkNotNullParameter(assistant, "assistant");
        this.assistant = assistant;
        this.layer = str;
    }

    public /* synthetic */ DeskPersona(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "Mika" : str, (i & 2) != 0 ? null : str2);
    }

    public final String getAssistant() {
        return this.assistant;
    }

    public final String getLayer() {
        return this.layer;
    }
}
