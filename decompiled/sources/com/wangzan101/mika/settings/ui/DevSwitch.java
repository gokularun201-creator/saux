package com.wangzan101.mika.settings.ui;

import com.wangzan101.mika.core.agent.SpeedFlags;
import com.wangzan101.mika.core.screen.uistate.UiStates;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeveloperOptionsScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\u0015\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\tHÆ\u0003JG\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\tHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lcom/wangzan101/mika/settings/ui/DevSwitch;", "", "id", "", TerminalActivity.EXTRA_TITLE, "subtitle", UiStates.CHECKED, "", "change", "Lkotlin/Function1;", "Lcom/wangzan101/mika/core/agent/SpeedFlags;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;)V", "getId", "()Ljava/lang/String;", "getTitle", "getSubtitle", "getChecked", "()Z", "getChange", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DevSwitch {
    public static final int $stable = 0;
    private final Function1<Boolean, SpeedFlags> change;
    private final boolean checked;
    private final String id;
    private final String subtitle;
    private final String title;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DevSwitch copy$default(DevSwitch devSwitch, String str, String str2, String str3, boolean z, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            str = devSwitch.id;
        }
        if ((i & 2) != 0) {
            str2 = devSwitch.title;
        }
        String str4 = str2;
        if ((i & 4) != 0) {
            str3 = devSwitch.subtitle;
        }
        String str5 = str3;
        if ((i & 8) != 0) {
            z = devSwitch.checked;
        }
        boolean z2 = z;
        if ((i & 16) != 0) {
            function1 = devSwitch.change;
        }
        return devSwitch.copy(str, str4, str5, z2, function1);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getChecked() {
        return this.checked;
    }

    public final Function1<Boolean, SpeedFlags> component5() {
        return this.change;
    }

    public final DevSwitch copy(String id, String title, String subtitle, boolean checked, Function1<? super Boolean, SpeedFlags> change) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(change, "change");
        return new DevSwitch(id, title, subtitle, checked, change);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DevSwitch)) {
            return false;
        }
        DevSwitch devSwitch = (DevSwitch) other;
        return Intrinsics.areEqual(this.id, devSwitch.id) && Intrinsics.areEqual(this.title, devSwitch.title) && Intrinsics.areEqual(this.subtitle, devSwitch.subtitle) && this.checked == devSwitch.checked && Intrinsics.areEqual(this.change, devSwitch.change);
    }

    public int hashCode() {
        return (((((((this.id.hashCode() * 31) + this.title.hashCode()) * 31) + this.subtitle.hashCode()) * 31) + Boolean.hashCode(this.checked)) * 31) + this.change.hashCode();
    }

    public String toString() {
        return "DevSwitch(id=" + this.id + ", title=" + this.title + ", subtitle=" + this.subtitle + ", checked=" + this.checked + ", change=" + this.change + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DevSwitch(String id, String title, String subtitle, boolean z, Function1<? super Boolean, SpeedFlags> change) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(change, "change");
        this.id = id;
        this.title = title;
        this.subtitle = subtitle;
        this.checked = z;
        this.change = change;
    }

    public final Function1<Boolean, SpeedFlags> getChange() {
        return this.change;
    }

    public final boolean getChecked() {
        return this.checked;
    }

    public final String getId() {
        return this.id;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getTitle() {
        return this.title;
    }
}
