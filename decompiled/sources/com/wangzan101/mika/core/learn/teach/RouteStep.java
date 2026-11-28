package com.wangzan101.mika.core.learn.teach;

import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TeachRoute.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J+\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/core/learn/teach/RouteStep;", "", KnowledgeIndex.APP, "", "text", "kind", "Lcom/wangzan101/mika/core/learn/teach/TeachKind;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/learn/teach/TeachKind;)V", "getApp", "()Ljava/lang/String;", "getText", "getKind", "()Lcom/wangzan101/mika/core/learn/teach/TeachKind;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RouteStep {
    private final String app;
    private final TeachKind kind;
    private final String text;

    public static /* synthetic */ RouteStep copy$default(RouteStep routeStep, String str, String str2, TeachKind teachKind, int i, Object obj) {
        if ((i & 1) != 0) {
            str = routeStep.app;
        }
        if ((i & 2) != 0) {
            str2 = routeStep.text;
        }
        if ((i & 4) != 0) {
            teachKind = routeStep.kind;
        }
        return routeStep.copy(str, str2, teachKind);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getApp() {
        return this.app;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TeachKind getKind() {
        return this.kind;
    }

    public final RouteStep copy(String app, String text, TeachKind kind) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new RouteStep(app, text, kind);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RouteStep)) {
            return false;
        }
        RouteStep routeStep = (RouteStep) other;
        return Intrinsics.areEqual(this.app, routeStep.app) && Intrinsics.areEqual(this.text, routeStep.text) && this.kind == routeStep.kind;
    }

    public int hashCode() {
        String str = this.app;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.text.hashCode()) * 31;
        TeachKind teachKind = this.kind;
        return iHashCode + (teachKind != null ? teachKind.hashCode() : 0);
    }

    public String toString() {
        return "RouteStep(app=" + this.app + ", text=" + this.text + ", kind=" + this.kind + ")";
    }

    public RouteStep(String str, String text, TeachKind teachKind) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.app = str;
        this.text = text;
        this.kind = teachKind;
    }

    public final String getApp() {
        return this.app;
    }

    public final TeachKind getKind() {
        return this.kind;
    }

    public final String getText() {
        return this.text;
    }
}
