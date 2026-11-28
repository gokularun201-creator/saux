package com.wangzan101.mika.personal.ui;

import androidx.compose.ui.graphics.vector.ImageVector;
import com.wangzan101.mika.R;
import com.wangzan101.mika.ui.theme.MikaIcons;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: PersonalAgentScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/wangzan101/mika/personal/ui/PersonalProfileTab;", "", "label", "", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "<init>", "(Ljava/lang/String;IILandroidx/compose/ui/graphics/vector/ImageVector;)V", "getLabel", "()I", "getIcon", "()Landroidx/compose/ui/graphics/vector/ImageVector;", "Tasks", "Memory", "Skills", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum PersonalProfileTab {
    Tasks(R.string.personal_tab_tasks, MikaIcons.INSTANCE.getLines()),
    Memory(R.string.personal_tab_memory, MikaIcons.INSTANCE.getBook()),
    Skills(R.string.personal_tab_skills, MikaIcons.INSTANCE.getSpark());

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final ImageVector icon;
    private final int label;

    public static EnumEntries<PersonalProfileTab> getEntries() {
        return $ENTRIES;
    }

    PersonalProfileTab(int i, ImageVector imageVector) {
        this.label = i;
        this.icon = imageVector;
    }

    public final ImageVector getIcon() {
        return this.icon;
    }

    public final int getLabel() {
        return this.label;
    }
}
