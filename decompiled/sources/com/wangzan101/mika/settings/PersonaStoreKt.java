package com.wangzan101.mika.settings;

import com.wangzan101.mika.core.prompt.PersonaPrompt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PersonaStore.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u0015\u0010\u0005\u001a\u00020\u0006*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"assistant", "", "Lcom/wangzan101/mika/settings/Persona;", "getAssistant", "(Lcom/wangzan101/mika/settings/Persona;)Ljava/lang/String;", "changesNothing", "", "getChangesNothing", "(Lcom/wangzan101/mika/settings/Persona;)Z", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PersonaStoreKt {
    public static final String getAssistant(Persona persona) {
        Intrinsics.checkNotNullParameter(persona, "<this>");
        return PersonaPrompt.INSTANCE.nickname(persona.getNickname());
    }

    public static final boolean getChangesNothing(Persona persona) {
        Intrinsics.checkNotNullParameter(persona, "<this>");
        return persona.getStyle().isDefault() && StringsKt.isBlank(persona.getPrompt()) && Intrinsics.areEqual(getAssistant(persona), "Saux");
    }
}
