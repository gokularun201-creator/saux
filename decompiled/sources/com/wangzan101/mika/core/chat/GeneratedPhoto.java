package com.wangzan101.mika.core.chat;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.PageDialog;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GeneratedPhoto.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0013JD\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013¨\u0006!"}, d2 = {"Lcom/wangzan101/mika/core/chat/GeneratedPhoto;", "", "path", "", "width", "", "height", PageDialog.PROMPT, "atMs", "", "<init>", "(Ljava/lang/String;IILjava/lang/String;Ljava/lang/Long;)V", "getPath", "()Ljava/lang/String;", "getWidth", "()I", "getHeight", "getPrompt", "getAtMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;IILjava/lang/String;Ljava/lang/Long;)Lcom/wangzan101/mika/core/chat/GeneratedPhoto;", "equals", "", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class GeneratedPhoto {
    private final Long atMs;
    private final int height;
    private final String path;
    private final String prompt;
    private final int width;

    public static /* synthetic */ GeneratedPhoto copy$default(GeneratedPhoto generatedPhoto, String str, int i, int i2, String str2, Long l, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = generatedPhoto.path;
        }
        if ((i3 & 2) != 0) {
            i = generatedPhoto.width;
        }
        int i4 = i;
        if ((i3 & 4) != 0) {
            i2 = generatedPhoto.height;
        }
        int i5 = i2;
        if ((i3 & 8) != 0) {
            str2 = generatedPhoto.prompt;
        }
        String str3 = str2;
        if ((i3 & 16) != 0) {
            l = generatedPhoto.atMs;
        }
        return generatedPhoto.copy(str, i4, i5, str3, l);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getHeight() {
        return this.height;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPrompt() {
        return this.prompt;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Long getAtMs() {
        return this.atMs;
    }

    public final GeneratedPhoto copy(String path, int width, int height, String prompt, Long atMs) {
        Intrinsics.checkNotNullParameter(path, "path");
        return new GeneratedPhoto(path, width, height, prompt, atMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GeneratedPhoto)) {
            return false;
        }
        GeneratedPhoto generatedPhoto = (GeneratedPhoto) other;
        return Intrinsics.areEqual(this.path, generatedPhoto.path) && this.width == generatedPhoto.width && this.height == generatedPhoto.height && Intrinsics.areEqual(this.prompt, generatedPhoto.prompt) && Intrinsics.areEqual(this.atMs, generatedPhoto.atMs);
    }

    public int hashCode() {
        int iHashCode = ((((this.path.hashCode() * 31) + Integer.hashCode(this.width)) * 31) + Integer.hashCode(this.height)) * 31;
        String str = this.prompt;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.atMs;
        return iHashCode2 + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        return "GeneratedPhoto(path=" + this.path + ", width=" + this.width + ", height=" + this.height + ", prompt=" + this.prompt + ", atMs=" + this.atMs + ")";
    }

    public GeneratedPhoto(String path, int i, int i2, String str, Long l) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.path = path;
        this.width = i;
        this.height = i2;
        this.prompt = str;
        this.atMs = l;
    }

    public /* synthetic */ GeneratedPhoto(String str, int i, int i2, String str2, Long l, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i3 & 2) != 0 ? 0 : i, (i3 & 4) != 0 ? 0 : i2, (i3 & 8) != 0 ? null : str2, (i3 & 16) != 0 ? null : l);
    }

    public final String getPath() {
        return this.path;
    }

    public final int getWidth() {
        return this.width;
    }

    public final int getHeight() {
        return this.height;
    }

    public final String getPrompt() {
        return this.prompt;
    }

    public final Long getAtMs() {
        return this.atMs;
    }
}
