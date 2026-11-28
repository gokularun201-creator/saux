package com.wangzan101.mika.capsule;

import androidx.compose.ui.geometry.Rect;
import com.wangzan101.mika.R;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CapsuleVoice.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0017B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0005J\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0010J\u0010\u0010\u0014\u001a\u00020\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/capsule/CapsuleVoice;", "", "<init>", "()V", "SENT_CHARS", "", "drop", "Lcom/wangzan101/mika/capsule/CapsuleVoice$Drop;", "x", "", "y", "cancel", "Landroidx/compose/ui/geometry/Rect;", "edit", "slopPx", "sent", "", "kind", "Lcom/wangzan101/mika/capsule/CardInputKind;", "text", TerminalActivity.EXTRA_TITLE, "card", "Lcom/wangzan101/mika/capsule/CardView;", "Drop", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CapsuleVoice {
    public static final int $stable = 0;
    public static final CapsuleVoice INSTANCE = new CapsuleVoice();
    private static final int SENT_CHARS = 12;

    /* JADX INFO: compiled from: CapsuleVoice.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/capsule/CapsuleVoice$Drop;", "", "<init>", "(Ljava/lang/String;I)V", "Send", "Edit", "Cancel", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Drop {
        Send,
        Edit,
        Cancel;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Drop> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: CapsuleVoice.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CardInputKind.values().length];
            try {
                iArr[CardInputKind.Steer.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CardInputKind.Answer.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CardInputKind.Continue.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CardInputKind.Start.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private CapsuleVoice() {
    }

    private static final boolean drop$hit(Rect rect, float f, int i, float f2) {
        if (!rect.isEmpty()) {
            float f3 = i;
            if (f >= rect.getLeft() - f3 && f <= rect.getRight() + f3 && f2 >= rect.getTop() - f3 && f2 <= rect.getBottom() + f3) {
                return true;
            }
        }
        return false;
    }

    public final Drop drop(float x, float y, Rect cancel, Rect edit, int slopPx) {
        Intrinsics.checkNotNullParameter(cancel, "cancel");
        Intrinsics.checkNotNullParameter(edit, "edit");
        if (drop$hit(cancel, x, slopPx, y)) {
            return Drop.Cancel;
        }
        return drop$hit(edit, x, slopPx, y) ? Drop.Edit : Drop.Send;
    }

    public final String sent(CardInputKind kind, String text) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(text, "text");
        String string = StringsKt.trim((CharSequence) text).toString();
        if (string.length() > 12) {
            string = StringsKt.take(string, 12) + "…";
        }
        int i = WhenMappings.$EnumSwitchMapping$0[kind.ordinal()];
        if (i == 1) {
            return UiTextKt.tr(R.string.capsule_voice_steered, string);
        }
        if (i == 2) {
            return UiTextKt.tr(R.string.capsule_voice_answered, string);
        }
        if (i == 3 || i == 4) {
            return UiTextKt.tr(R.string.capsule_voice_sent, string);
        }
        throw new NoWhenBranchMatchedException();
    }

    public final String title(CardView card) {
        CardInput cardInputInput;
        CardInputKind kind;
        String goal;
        String title;
        CapsuleRun run;
        String strTr;
        String strTr2;
        if (card == null || (cardInputInput = CapsuleCards.INSTANCE.input(card)) == null || (kind = cardInputInput.getKind()) == null) {
            return UiTextKt.tr(R.string.voice_listening, new Object[0]);
        }
        String str = null;
        if (card instanceof CardView.Detail) {
            goal = ((CardView.Detail) card).getRun().getRun().getGoal();
        } else {
            if (card instanceof CardView.Chat) {
                CardView.Chat chat = (CardView.Chat) card;
                CardRun run2 = chat.getRun();
                if (run2 == null || (run = run2.getRun()) == null || (title = run.getGoal()) == null) {
                    title = chat.getTitle();
                    if (chat.getTarget() != null) {
                    }
                }
                goal = title;
            } else if (!(card instanceof CardView.Kept)) {
                throw new NoWhenBranchMatchedException();
            }
            goal = null;
        }
        if (goal != null && !StringsKt.isBlank(goal)) {
            str = goal;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[kind.ordinal()];
        if (i == 1) {
            return (str == null || (strTr = UiTextKt.tr(R.string.voice_steer_to, str)) == null) ? UiTextKt.tr(R.string.voice_listening, new Object[0]) : strTr;
        }
        if (i == 2) {
            return UiTextKt.tr(R.string.capsule_voice_answer_title, new Object[0]);
        }
        if (i == 3 || i == 4) {
            return (str == null || (strTr2 = UiTextKt.tr(R.string.capsule_voice_continue_title, str)) == null) ? UiTextKt.tr(R.string.voice_listening, new Object[0]) : strTr2;
        }
        throw new NoWhenBranchMatchedException();
    }
}
