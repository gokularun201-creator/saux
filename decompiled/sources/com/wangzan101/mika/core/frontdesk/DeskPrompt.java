package com.wangzan101.mika.core.frontdesk;

import com.wangzan101.mika.core.prompt.PersonaPrompt;
import com.wangzan101.mika.core.prompt.Prompts;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.task.TaskService;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeskPrompt.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tJ\u0016\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005¨\u0006\r"}, d2 = {"Lcom/wangzan101/mika/core/frontdesk/DeskPrompt;", "", "<init>", "()V", "user", "", "spoken", "", "persona", "Lcom/wangzan101/mika/core/frontdesk/DeskPersona;", "phone", TaskService.EXTRA_BRIEF, "policy", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeskPrompt {
    public static final DeskPrompt INSTANCE = new DeskPrompt();

    private DeskPrompt() {
    }

    public static /* synthetic */ String user$default(DeskPrompt deskPrompt, boolean z, DeskPersona deskPersona, int i, Object obj) {
        if ((i & 2) != 0) {
            deskPersona = new DeskPersona(null, null, 3, null);
        }
        return deskPrompt.user(z, deskPersona);
    }

    public final String user(boolean spoken, DeskPersona persona) {
        Intrinsics.checkNotNullParameter(persona, "persona");
        String strNickname = PersonaPrompt.INSTANCE.nickname(persona.getAssistant());
        String[] strArr = new String[3];
        strArr[0] = Prompts.INSTANCE.fill(Prompts.INSTANCE.role("front_desk"), MapsKt.mapOf(TuplesKt.to("assistant", strNickname)));
        strArr[1] = Intrinsics.areEqual(strNickname, "Mika") ? null : Prompts.INSTANCE.fill(Prompts.INSTANCE.read("persona/renamed.md"), MapsKt.mapOf(TuplesKt.to("assistant", strNickname)));
        strArr[2] = persona.getLayer();
        String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr), "\n\n", null, null, 0, null, null, 62, null);
        return spoken ? "You are talking by voice: every word you write is read aloud by speech synthesis. Reply in short, natural spoken sentences in the language the other person speaks, usually a sentence or two a turn; say more only when asked for detail. No markdown, lists, emoji, links or code.\n\n" + strJoinToString$default : strJoinToString$default;
    }

    public final String phone(String brief, String policy) {
        Intrinsics.checkNotNullParameter(brief, "brief");
        Intrinsics.checkNotNullParameter(policy, "policy");
        return "You are talking by voice: every word you write is read aloud by speech synthesis. Reply in short, natural spoken sentences in the language the other person speaks, usually a sentence or two a turn; say more only when asked for detail. No markdown, lists, emoji, links or code.\n\n" + Prompts.INSTANCE.fill(Prompts.INSTANCE.role("front_desk_phone"), MapsKt.mapOf(TuplesKt.to(TaskService.EXTRA_BRIEF, brief), TuplesKt.to("policy", policy)));
    }
}
