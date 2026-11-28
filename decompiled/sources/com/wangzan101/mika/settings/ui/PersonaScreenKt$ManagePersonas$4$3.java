package com.wangzan101.mika.settings.ui;

import androidx.compose.material3.ButtonKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.TestTagKt;
import com.wangzan101.mika.settings.Persona;
import com.wangzan101.mika.settings.PersonaStore;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: PersonaScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class PersonaScreenKt$ManagePersonas$4$3 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MutableState<Persona> $deleting$delegate;
    final /* synthetic */ Persona $p;
    final /* synthetic */ PersonaStore $store;

    PersonaScreenKt$ManagePersonas$4$3(PersonaStore personaStore, Persona persona, MutableState<Persona> mutableState) {
        this.$store = personaStore;
        this.$p = persona;
        this.$deleting$delegate = mutableState;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(PersonaStore personaStore, Persona persona, MutableState mutableState) {
        personaStore.delete(persona.getId());
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    public final void invoke(Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-658660101, i, -1, "com.wangzan101.mika.settings.ui.ManagePersonas.<anonymous>.<anonymous> (PersonaScreen.kt:327)");
        }
        composer.startReplaceGroup(-1746271574);
        boolean zChangedInstance = composer.changedInstance(this.$store) | composer.changedInstance(this.$p);
        final PersonaStore personaStore = this.$store;
        final Persona persona = this.$p;
        final MutableState<Persona> mutableState = this.$deleting$delegate;
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.PersonaScreenKt$ManagePersonas$4$3$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PersonaScreenKt$ManagePersonas$4$3.invoke$lambda$1$lambda$0(personaStore, persona, mutableState);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        ButtonKt.TextButton((Function0) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "persona-delete-confirm"), false, null, null, null, null, null, null, ComposableSingletons$PersonaScreenKt.INSTANCE.m8478getLambda$808820962$app_release(), composer, 805306416, TarConstants.XSTAR_MAGIC_OFFSET);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
