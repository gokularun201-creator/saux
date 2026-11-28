package com.wangzan101.mika.settings.ui;

import com.wangzan101.mika.core.prompt.PersonaStyle;
import com.wangzan101.mika.core.screen.uistate.UiStates;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PersonaScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0002\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R#\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/wangzan101/mika/settings/ui/StyleOption;", "", "tag", "", TerminalActivity.EXTRA_TITLE, "", "about", "choices", "", UiStates.SELECTED, "pick", "Lkotlin/Function2;", "Lcom/wangzan101/mika/core/prompt/PersonaStyle;", "<init>", "(Ljava/lang/String;ILjava/lang/Integer;Ljava/util/List;ILkotlin/jvm/functions/Function2;)V", "getTag", "()Ljava/lang/String;", "getTitle", "()I", "getAbout", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getChoices", "()Ljava/util/List;", "getSelected", "getPick", "()Lkotlin/jvm/functions/Function2;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class StyleOption {
    private final Integer about;
    private final List<Integer> choices;
    private final Function2<PersonaStyle, Integer, PersonaStyle> pick;
    private final int selected;
    private final String tag;
    private final int title;

    /* JADX WARN: Multi-variable type inference failed */
    public StyleOption(String tag, int i, Integer num, List<Integer> choices, int i2, Function2<? super PersonaStyle, ? super Integer, PersonaStyle> pick) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(choices, "choices");
        Intrinsics.checkNotNullParameter(pick, "pick");
        this.tag = tag;
        this.title = i;
        this.about = num;
        this.choices = choices;
        this.selected = i2;
        this.pick = pick;
    }

    public final String getTag() {
        return this.tag;
    }

    public final int getTitle() {
        return this.title;
    }

    public final Integer getAbout() {
        return this.about;
    }

    public final List<Integer> getChoices() {
        return this.choices;
    }

    public final int getSelected() {
        return this.selected;
    }

    public final Function2<PersonaStyle, Integer, PersonaStyle> getPick() {
        return this.pick;
    }
}
