package com.wangzan101.mika.chat.ui;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatPlusSheet.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/chat/ui/PlusSkill;", "", "name", "", "display", "description", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getDisplay", "getDescription", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PlusSkill {
    public static final int $stable = 0;
    private final String description;
    private final String display;
    private final String name;

    public static /* synthetic */ PlusSkill copy$default(PlusSkill plusSkill, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = plusSkill.name;
        }
        if ((i & 2) != 0) {
            str2 = plusSkill.display;
        }
        if ((i & 4) != 0) {
            str3 = plusSkill.description;
        }
        return plusSkill.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDisplay() {
        return this.display;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    public final PlusSkill copy(String name, String display, String description) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(display, "display");
        Intrinsics.checkNotNullParameter(description, "description");
        return new PlusSkill(name, display, description);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlusSkill)) {
            return false;
        }
        PlusSkill plusSkill = (PlusSkill) other;
        return Intrinsics.areEqual(this.name, plusSkill.name) && Intrinsics.areEqual(this.display, plusSkill.display) && Intrinsics.areEqual(this.description, plusSkill.description);
    }

    public int hashCode() {
        return (((this.name.hashCode() * 31) + this.display.hashCode()) * 31) + this.description.hashCode();
    }

    public String toString() {
        return "PlusSkill(name=" + this.name + ", display=" + this.display + ", description=" + this.description + ")";
    }

    public PlusSkill(String name, String display, String description) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(display, "display");
        Intrinsics.checkNotNullParameter(description, "description");
        this.name = name;
        this.display = display;
        this.description = description;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getDisplay() {
        return this.display;
    }

    public final String getName() {
        return this.name;
    }
}
