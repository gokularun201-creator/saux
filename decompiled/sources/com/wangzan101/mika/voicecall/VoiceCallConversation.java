package com.wangzan101.mika.voicecall;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VoiceCallConversation.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J4\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n¨\u0006\u000b"}, d2 = {"Lcom/wangzan101/mika/voicecall/VoiceCallConversation;", "", "<init>", "()V", "pick", "", "showing", "parentOf", "Lkotlin/Function1;", "claim", "Lkotlin/Function0;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VoiceCallConversation {
    public static final int $stable = 0;
    public static final VoiceCallConversation INSTANCE = new VoiceCallConversation();

    private VoiceCallConversation() {
    }

    public final String pick(String showing, Function1<? super String, String> parentOf, Function0<String> claim) {
        Intrinsics.checkNotNullParameter(parentOf, "parentOf");
        Intrinsics.checkNotNullParameter(claim, "claim");
        if (showing != null) {
            String strInvoke = parentOf.invoke(showing);
            if (strInvoke != null) {
                showing = strInvoke;
            }
            if (showing != null) {
                return showing;
            }
        }
        return claim.invoke();
    }
}
