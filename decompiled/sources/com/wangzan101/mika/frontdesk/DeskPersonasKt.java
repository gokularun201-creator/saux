package com.wangzan101.mika.frontdesk;

import com.wangzan101.mika.MikaApp;
import com.wangzan101.mika.core.frontdesk.DeskPersona;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.prompt.PersonaPrompt;
import com.wangzan101.mika.settings.FeatureFlags;
import com.wangzan101.mika.settings.Persona;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeskPersonas.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003¨\u0006\u0004"}, d2 = {"deskPersona", "Lcom/wangzan101/mika/core/frontdesk/DeskPersona;", KnowledgeIndex.APP, "Lcom/wangzan101/mika/MikaApp;", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class DeskPersonasKt {
    public static final DeskPersona deskPersona(MikaApp app) {
        Intrinsics.checkNotNullParameter(app, "app");
        Persona personaActive = FeatureFlags.INSTANCE.get(app).persona() ? app.getPersonas().active() : null;
        String strNickname = PersonaPrompt.INSTANCE.nickname(personaActive != null ? personaActive.getNickname() : null);
        return new DeskPersona(strNickname, personaActive != null ? PersonaPrompt.INSTANCE.layer(personaActive.getName(), personaActive.getPrompt(), personaActive.getStyle(), strNickname) : null);
    }
}
