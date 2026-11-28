package com.wangzan101.mika.setup.ui;

import androidx.compose.ui.graphics.vector.ImageVector;
import com.wangzan101.mika.R;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import com.wangzan101.mika.ui.theme.MikaIcons;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WelcomeScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0013B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007R\u0011\u0010\f\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\r\u0010\u0007R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/setup/ui/WelcomeCopy;", "", "<init>", "()V", "TITLE", "", "getTITLE", "()Ljava/lang/String;", "LEAD", "getLEAD", "NOTE", "getNOTE", "START", "getSTART", "FEATURES", "", "Lcom/wangzan101/mika/setup/ui/WelcomeCopy$Item;", "getFEATURES", "()Ljava/util/List;", "Item", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WelcomeCopy {
    public static final int $stable = 0;
    public static final WelcomeCopy INSTANCE = new WelcomeCopy();

    private WelcomeCopy() {
    }

    public final String getTITLE() {
        return UiTextKt.tr(R.string.welcome_title, new Object[0]);
    }

    public final String getLEAD() {
        return UiTextKt.tr(R.string.welcome_lead, new Object[0]);
    }

    public final String getNOTE() {
        return UiTextKt.tr(R.string.welcome_note, new Object[0]);
    }

    public final String getSTART() {
        return UiTextKt.tr(R.string.welcome_start, new Object[0]);
    }

    /* JADX INFO: compiled from: WelcomeScreen.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/setup/ui/WelcomeCopy$Item;", "", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", TerminalActivity.EXTRA_TITLE, "", "body", "<init>", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Ljava/lang/String;)V", "getIcon", "()Landroidx/compose/ui/graphics/vector/ImageVector;", "getTitle", "()Ljava/lang/String;", "getBody", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Item {
        public static final int $stable = 0;
        private final String body;
        private final ImageVector icon;
        private final String title;

        public static /* synthetic */ Item copy$default(Item item, ImageVector imageVector, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                imageVector = item.icon;
            }
            if ((i & 2) != 0) {
                str = item.title;
            }
            if ((i & 4) != 0) {
                str2 = item.body;
            }
            return item.copy(imageVector, str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ImageVector getIcon() {
            return this.icon;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getBody() {
            return this.body;
        }

        public final Item copy(ImageVector icon, String title, String body) {
            Intrinsics.checkNotNullParameter(icon, "icon");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(body, "body");
            return new Item(icon, title, body);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Item)) {
                return false;
            }
            Item item = (Item) other;
            return Intrinsics.areEqual(this.icon, item.icon) && Intrinsics.areEqual(this.title, item.title) && Intrinsics.areEqual(this.body, item.body);
        }

        public int hashCode() {
            return (((this.icon.hashCode() * 31) + this.title.hashCode()) * 31) + this.body.hashCode();
        }

        public String toString() {
            return "Item(icon=" + this.icon + ", title=" + this.title + ", body=" + this.body + ")";
        }

        public Item(ImageVector icon, String title, String body) {
            Intrinsics.checkNotNullParameter(icon, "icon");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(body, "body");
            this.icon = icon;
            this.title = title;
            this.body = body;
        }

        public final String getBody() {
            return this.body;
        }

        public final ImageVector getIcon() {
            return this.icon;
        }

        public final String getTitle() {
            return this.title;
        }
    }

    public final List<Item> getFEATURES() {
        return CollectionsKt.listOf((Object[]) new Item[]{new Item(MikaIcons.INSTANCE.getApps(), UiTextKt.tr(R.string.welcome_apps, new Object[0]), UiTextKt.tr(R.string.welcome_apps_body, new Object[0])), new Item(MikaIcons.INSTANCE.getGlobe(), UiTextKt.tr(R.string.welcome_web, new Object[0]), UiTextKt.tr(R.string.welcome_web_body, new Object[0])), new Item(MikaIcons.INSTANCE.getDoc(), UiTextKt.tr(R.string.welcome_files, new Object[0]), UiTextKt.tr(R.string.welcome_files_body, new Object[0])), new Item(MikaIcons.INSTANCE.getClock(), UiTextKt.tr(R.string.welcome_schedule, new Object[0]), UiTextKt.tr(R.string.welcome_schedule_body, new Object[0]))});
    }
}
