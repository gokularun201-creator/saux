package com.wangzan101.mika.settings;

import com.wangzan101.mika.core.prompt.PersonaPrompt;
import com.wangzan101.mika.core.prompt.PersonaStyle;
import com.wangzan101.mika.core.screen.uistate.PageDialog;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;

/* JADX INFO: compiled from: PersonaStore.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 >2\u00020\u0001:\u0002=>B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0015\u001a\u0004\u0018\u00010\fJ\u0010\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u000eJ\u0012\u0010\u0019\u001a\u0004\u0018\u00010\f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u000eJ5\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\f0\u001b2\u0006\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u000e2\b\b\u0002\u0010\u001f\u001a\u00020 ¢\u0006\u0004\b!\u0010\"J/\u0010#\u001a\b\u0012\u0004\u0012\u00020\f0\u001b2\u0006\u0010$\u001a\u00020\u000e2\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0&¢\u0006\u0004\b'\u0010(J\u001b\u0010)\u001a\b\u0012\u0004\u0012\u00020\f0\u001b2\u0006\u0010\u001c\u001a\u00020\u000e¢\u0006\u0004\b*\u0010+J#\u0010,\u001a\b\u0012\u0004\u0012\u00020\f0\u001b2\u0006\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u000e¢\u0006\u0004\b-\u0010.J\u001b\u0010/\u001a\b\u0012\u0004\u0012\u00020\f0\u001b2\u0006\u00100\u001a\u00020\f¢\u0006\u0004\b1\u00102J1\u00103\u001a\b\u0012\u0004\u0012\u00020\f0\u001b2\u0006\u0010\u0018\u001a\u00020\u000e2\u0014\b\u0002\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0&¢\u0006\u0004\b4\u0010(J\u000e\u00105\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u000eJ\b\u00106\u001a\u000207H\u0002J\u0010\u00108\u001a\u0002072\u0006\u00100\u001a\u00020\fH\u0002J\"\u00109\u001a\u0002072\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000eH\u0002J\b\u0010;\u001a\u00020<H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012¨\u0006?"}, d2 = {"Lcom/wangzan101/mika/settings/PersonaStore;", "", "dir", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "file", "json", "Lkotlinx/serialization/json/Json;", "_personas", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/wangzan101/mika/settings/Persona;", "_activeId", "", "personas", "Lkotlinx/coroutines/flow/StateFlow;", "getPersonas", "()Lkotlinx/coroutines/flow/StateFlow;", "activeId", "getActiveId", "active", "setActive", "", "id", "get", "add", "Lkotlin/Result;", "name", "description", PageDialog.PROMPT, "style", "Lcom/wangzan101/mika/core/prompt/PersonaStyle;", "add-BWLJW6A", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/prompt/PersonaStyle;)Ljava/lang/Object;", "editActive", "defaultName", "change", "Lkotlin/Function1;", "editActive-gIAlu-s", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "create", "create-IoAF18A", "(Ljava/lang/String;)Ljava/lang/Object;", "rename", "rename-gIAlu-s", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;", "update", "persona", "update-IoAF18A", "(Lcom/wangzan101/mika/settings/Persona;)Ljava/lang/Object;", "duplicate", "duplicate-gIAlu-s", "delete", "checkRoom", "", "validate", "save", "list", "load", "Lcom/wangzan101/mika/settings/PersonaStore$Loaded;", "Loaded", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PersonaStore {
    public static final int MAX_DESCRIPTION = 160;
    public static final int MAX_PERSONAS = 20;
    private final MutableStateFlow<String> _activeId;
    private final MutableStateFlow<List<Persona>> _personas;
    private final StateFlow<String> activeId;
    private final File dir;
    private final File file;
    private final Json json;
    private final StateFlow<List<Persona>> personas;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Regex ID = new Regex("[A-Za-z0-9_-]{1,64}");

    public PersonaStore(File dir) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        this.dir = dir;
        this.file = new File(dir, "personas.json");
        this.json = JsonKt.Json$default(null, new Function1() { // from class: com.wangzan101.mika.settings.PersonaStore$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PersonaStore.json$lambda$0((JsonBuilder) obj);
            }
        }, 1, null);
        Loaded loadedLoad = load();
        MutableStateFlow<List<Persona>> MutableStateFlow = StateFlowKt.MutableStateFlow(loadedLoad.getPersonas());
        this._personas = MutableStateFlow;
        MutableStateFlow<String> MutableStateFlow2 = StateFlowKt.MutableStateFlow(loadedLoad.getActive());
        this._activeId = MutableStateFlow2;
        this.personas = FlowKt.asStateFlow(MutableStateFlow);
        this.activeId = FlowKt.asStateFlow(MutableStateFlow2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setPrettyPrint(true);
        Json.setIgnoreUnknownKeys(true);
        Json.setEncodeDefaults(true);
        Json.setCoerceInputValues(true);
        return Unit.INSTANCE;
    }

    public final StateFlow<List<Persona>> getPersonas() {
        return this.personas;
    }

    public final StateFlow<String> getActiveId() {
        return this.activeId;
    }

    public final Persona active() {
        return get(this._activeId.getValue());
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0019 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:20:0x0049  */
    /* JADX WARN: Code duplicated, block: B:29:0x001b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:12:0x0019, please report this as an issue */
    public final synchronized boolean setActive(String id) {
        Object objM9749constructorimpl;
        if (id != null) {
            if (get(id) == null) {
                return false;
            }
            if (Intrinsics.areEqual(id, this._activeId.getValue())) {
                return true;
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                PersonaStore personaStore = this;
                save(this._personas.getValue(), id);
                objM9749constructorimpl = Result.m9749constructorimpl(true);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = false;
            }
            return ((Boolean) objM9749constructorimpl).booleanValue();
        }
        if (Intrinsics.areEqual(id, this._activeId.getValue())) {
            return true;
        }
        Result.Companion companion3 = Result.INSTANCE;
        PersonaStore personaStore2 = this;
        save(this._personas.getValue(), id);
        objM9749constructorimpl = Result.m9749constructorimpl(true);
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = false;
        }
        return ((Boolean) objM9749constructorimpl).booleanValue();
        throw th;
    }

    public final Persona get(String id) {
        Object obj = null;
        if (id == null) {
            return null;
        }
        if (!ID.matches(id)) {
            id = null;
        }
        if (id == null) {
            return null;
        }
        for (Object obj2 : this._personas.getValue()) {
            if (Intrinsics.areEqual(((Persona) obj2).getId(), id)) {
                obj = obj2;
                break;
            }
        }
        return (Persona) obj;
    }

    /* JADX INFO: renamed from: add-BWLJW6A$default, reason: not valid java name */
    public static /* synthetic */ Object m8348addBWLJW6A$default(PersonaStore personaStore, String str, String str2, String str3, PersonaStyle personaStyle, int i, Object obj) {
        if ((i & 8) != 0) {
            personaStyle = PersonaStyle.INSTANCE.getDEFAULT();
        }
        return personaStore.m8350addBWLJW6A(str, str2, str3, personaStyle);
    }

    /* JADX INFO: renamed from: add-BWLJW6A, reason: not valid java name */
    public final synchronized Object m8350addBWLJW6A(String name, String description, String prompt, PersonaStyle style) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(prompt, "prompt");
        Intrinsics.checkNotNullParameter(style, "style");
        try {
            Result.Companion companion = Result.INSTANCE;
            PersonaStore personaStore = this;
            long jCurrentTimeMillis = System.currentTimeMillis();
            Persona persona = new Persona((String) null, StringsKt.trim((CharSequence) name).toString(), StringsKt.trim((CharSequence) description).toString(), StringsKt.trim((CharSequence) prompt).toString(), style, (String) null, 0, jCurrentTimeMillis, jCurrentTimeMillis, false, 609, (DefaultConstructorMarker) null);
            validate(persona);
            checkRoom();
            save$default(this, CollectionsKt.plus((Collection<? extends Persona>) this._personas.getValue(), persona), null, 2, null);
            objM9749constructorimpl = Result.m9749constructorimpl(persona);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        return objM9749constructorimpl;
    }

    /* JADX INFO: renamed from: editActive-gIAlu-s, reason: not valid java name */
    public final synchronized Object m8353editActivegIAlus(String defaultName, Function1<? super Persona, Persona> change) {
        Object objM9749constructorimpl;
        Persona personaInvoke;
        Intrinsics.checkNotNullParameter(defaultName, "defaultName");
        Intrinsics.checkNotNullParameter(change, "change");
        try {
            Result.Companion companion = Result.INSTANCE;
            PersonaStore personaStore = this;
            Persona personaActive = active();
            if (personaActive != null) {
                Object objM8355updateIoAF18A = m8355updateIoAF18A(change.invoke(personaActive));
                ResultKt.throwOnFailure(objM8355updateIoAF18A);
                personaInvoke = (Persona) objM8355updateIoAF18A;
            } else {
                long jCurrentTimeMillis = System.currentTimeMillis();
                personaInvoke = change.invoke(new Persona((String) null, StringsKt.take(StringsKt.trim((CharSequence) defaultName).toString(), 40), (String) null, "", (PersonaStyle) null, (String) null, 0, jCurrentTimeMillis, jCurrentTimeMillis, false, 629, (DefaultConstructorMarker) null));
                if (!PersonaStoreKt.getChangesNothing(personaInvoke)) {
                    validate(personaInvoke);
                    checkRoom();
                    save(CollectionsKt.plus((Collection<? extends Persona>) this._personas.getValue(), personaInvoke), personaInvoke.getId());
                }
            }
            objM9749constructorimpl = Result.m9749constructorimpl(personaInvoke);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        return objM9749constructorimpl;
    }

    /* JADX INFO: renamed from: create-IoAF18A, reason: not valid java name */
    public final synchronized Object m8351createIoAF18A(String name) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(name, "name");
        try {
            Result.Companion companion = Result.INSTANCE;
            PersonaStore personaStore = this;
            long jCurrentTimeMillis = System.currentTimeMillis();
            Persona persona = new Persona((String) null, StringsKt.trim((CharSequence) name).toString(), (String) null, "", (PersonaStyle) null, (String) null, 0, jCurrentTimeMillis, jCurrentTimeMillis, false, 629, (DefaultConstructorMarker) null);
            validate(persona);
            checkRoom();
            save(CollectionsKt.plus((Collection<? extends Persona>) this._personas.getValue(), persona), persona.getId());
            objM9749constructorimpl = Result.m9749constructorimpl(persona);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        return objM9749constructorimpl;
    }

    /* JADX INFO: renamed from: rename-gIAlu-s, reason: not valid java name */
    public final synchronized Object m8354renamegIAlus(String id, String name) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        try {
            Result.Companion companion = Result.INSTANCE;
            PersonaStore personaStore = this;
            Persona persona = get(id);
            if (persona != null) {
                Object objM8355updateIoAF18A = m8355updateIoAF18A(persona.copy((60 & 1) != 0 ? persona.id : null, (60 & 2) != 0 ? persona.name : StringsKt.trim((CharSequence) name).toString(), (60 & 4) != 0 ? persona.description : null, (60 & 8) != 0 ? persona.prompt : null, (60 & 16) != 0 ? persona.style : null, (60 & 32) != 0 ? persona.nickname : null, (60 & 64) != 0 ? persona.revision : 0, (60 & 128) != 0 ? persona.createdAt : 0L, (60 & 256) != 0 ? persona.updatedAt : 0L, (60 & 512) != 0 ? persona.builtin : false));
                ResultKt.throwOnFailure(objM8355updateIoAF18A);
                objM9749constructorimpl = Result.m9749constructorimpl((Persona) objM8355updateIoAF18A);
            } else {
                throw new IllegalStateException("persona not found".toString());
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        return objM9749constructorimpl;
    }

    /* JADX INFO: renamed from: update-IoAF18A, reason: not valid java name */
    public final synchronized Object m8355updateIoAF18A(Persona persona) {
        Object objM9749constructorimpl;
        Object next;
        Intrinsics.checkNotNullParameter(persona, "persona");
        try {
            Result.Companion companion = Result.INSTANCE;
            PersonaStore personaStore = this;
            validate(persona);
            Iterator<T> it = this._personas.getValue().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((Persona) next).getId(), persona.getId()));
            Persona personaCopy = (Persona) next;
            if (personaCopy != null) {
                if (!Intrinsics.areEqual(persona.copy((60 & 1) != 0 ? persona.id : null, (60 & 2) != 0 ? persona.name : null, (60 & 4) != 0 ? persona.description : null, (60 & 8) != 0 ? persona.prompt : null, (60 & 16) != 0 ? persona.style : null, (60 & 32) != 0 ? persona.nickname : null, (60 & 64) != 0 ? persona.revision : personaCopy.getRevision(), (60 & 128) != 0 ? persona.createdAt : personaCopy.getCreatedAt(), (60 & 256) != 0 ? persona.updatedAt : personaCopy.getUpdatedAt(), (60 & 512) != 0 ? persona.builtin : personaCopy.getBuiltin()), personaCopy)) {
                    personaCopy = persona.copy((60 & 1) != 0 ? persona.id : null, (60 & 2) != 0 ? persona.name : null, (60 & 4) != 0 ? persona.description : null, (60 & 8) != 0 ? persona.prompt : null, (60 & 16) != 0 ? persona.style : null, (60 & 32) != 0 ? persona.nickname : null, (60 & 64) != 0 ? persona.revision : personaCopy.getRevision() + 1, (60 & 128) != 0 ? persona.createdAt : personaCopy.getCreatedAt(), (60 & 256) != 0 ? persona.updatedAt : System.currentTimeMillis(), (60 & 512) != 0 ? persona.builtin : personaCopy.getBuiltin());
                    List<Persona> value = this._personas.getValue();
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(value, 10));
                    for (Persona persona2 : value) {
                        if (Intrinsics.areEqual(persona2.getId(), persona.getId())) {
                            persona2 = personaCopy;
                        }
                        arrayList.add(persona2);
                    }
                    save$default(this, arrayList, null, 2, null);
                }
                objM9749constructorimpl = Result.m9749constructorimpl(personaCopy);
            } else {
                throw new IllegalStateException("persona not found".toString());
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        return objM9749constructorimpl;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: duplicate-gIAlu-s$default, reason: not valid java name */
    public static /* synthetic */ Object m8349duplicategIAlus$default(PersonaStore personaStore, String str, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = new Function1() { // from class: com.wangzan101.mika.settings.PersonaStore$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return PersonaStore.duplicate_gIAlu_s$lambda$11((String) obj2);
                }
            };
        }
        return personaStore.m8352duplicategIAlus(str, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String duplicate_gIAlu_s$lambda$11(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it + " (copy)";
    }

    /* JADX INFO: renamed from: duplicate-gIAlu-s, reason: not valid java name */
    public final synchronized Object m8352duplicategIAlus(String id, Function1<? super String, String> name) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        try {
            Result.Companion companion = Result.INSTANCE;
            PersonaStore personaStore = this;
            Persona persona = get(id);
            if (persona == null) {
                throw new IllegalStateException("persona not found".toString());
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            Persona personaCopy = persona.copy((60 & 1) != 0 ? persona.id : string, (60 & 2) != 0 ? persona.name : StringsKt.take(StringsKt.trim((CharSequence) name.invoke(persona.getName())).toString(), 40), (60 & 4) != 0 ? persona.description : null, (60 & 8) != 0 ? persona.prompt : null, (60 & 16) != 0 ? persona.style : null, (60 & 32) != 0 ? persona.nickname : null, (60 & 64) != 0 ? persona.revision : 1, (60 & 128) != 0 ? persona.createdAt : jCurrentTimeMillis, (60 & 256) != 0 ? persona.updatedAt : jCurrentTimeMillis, (60 & 512) != 0 ? persona.builtin : false);
            validate(personaCopy);
            checkRoom();
            save$default(this, CollectionsKt.plus((Collection<? extends Persona>) this._personas.getValue(), personaCopy), null, 2, null);
            objM9749constructorimpl = Result.m9749constructorimpl(personaCopy);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        return objM9749constructorimpl;
    }

    public final synchronized boolean delete(String id) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(id, "id");
        Persona persona = get(id);
        if (persona == null) {
            return false;
        }
        if (persona.getBuiltin()) {
            return false;
        }
        List<Persona> value = this._personas.getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : value) {
            if (!Intrinsics.areEqual(((Persona) obj).getId(), id)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        try {
            Result.Companion companion = Result.INSTANCE;
            PersonaStore personaStore = this;
            String value2 = this._activeId.getValue();
            if (Intrinsics.areEqual(value2, id)) {
                value2 = null;
            }
            save(arrayList2, value2);
            objM9749constructorimpl = Result.m9749constructorimpl(true);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = false;
        }
        return ((Boolean) objM9749constructorimpl).booleanValue();
    }

    private final void checkRoom() {
        if (this._personas.getValue().size() >= 20) {
            throw new IllegalStateException("too many personas".toString());
        }
    }

    private final void validate(Persona persona) {
        if (!ID.matches(persona.getId())) {
            throw new IllegalArgumentException("invalid persona id".toString());
        }
        if (StringsKt.isBlank(persona.getName())) {
            throw new IllegalArgumentException("name is required".toString());
        }
        if (persona.getName().length() > 40) {
            throw new IllegalArgumentException("name is too long".toString());
        }
        if (persona.getDescription().length() > 160) {
            throw new IllegalArgumentException("description is too long".toString());
        }
        if (persona.getPrompt().length() > 4000) {
            throw new IllegalArgumentException("prompt is too long".toString());
        }
        if (!PersonaPrompt.INSTANCE.nicknameAccepted(persona.getNickname())) {
            throw new IllegalArgumentException("nickname has characters that cannot be used".toString());
        }
    }

    static /* synthetic */ void save$default(PersonaStore personaStore, List list, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = personaStore._activeId.getValue();
        }
        personaStore.save(list, str);
    }

    private final synchronized void save(List<Persona> list, String active) {
        this.dir.mkdirs();
        Json json = this.json;
        PersonaFile personaFile = new PersonaFile(0, list, active, 1, (DefaultConstructorMarker) null);
        json.getSerializersModule();
        String strEncodeToString = json.encodeToString(PersonaFile.INSTANCE.serializer(), personaFile);
        File file = new File(this.dir, this.file.getName() + ".tmp");
        FilesKt.writeText$default(file, strEncodeToString, null, 2, null);
        if (!file.renameTo(this.file)) {
            FilesKt.writeText$default(this.file, strEncodeToString, null, 2, null);
            file.delete();
        }
        this._personas.setValue(list);
        this._activeId.setValue(active);
    }

    /* JADX INFO: compiled from: PersonaStore.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/wangzan101/mika/settings/PersonaStore$Loaded;", "", "personas", "", "Lcom/wangzan101/mika/settings/Persona;", "active", "", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getPersonas", "()Ljava/util/List;", "getActive", "()Ljava/lang/String;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Loaded {
        private final String active;
        private final List<Persona> personas;

        public Loaded(List<Persona> personas, String str) {
            Intrinsics.checkNotNullParameter(personas, "personas");
            this.personas = personas;
            this.active = str;
        }

        public final String getActive() {
            return this.active;
        }

        public final List<Persona> getPersonas() {
            return this.personas;
        }
    }

    private final Loaded load() {
        Object objM9749constructorimpl;
        if (!this.file.isFile()) {
            return new Loaded(CollectionsKt.emptyList(), null);
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            PersonaStore personaStore = this;
            Json json = this.json;
            String text$default = FilesKt.readText$default(this.file, null, 1, null);
            json.getSerializersModule();
            PersonaFile personaFile = (PersonaFile) json.decodeFromString(PersonaFile.INSTANCE.serializer(), text$default);
            List<Persona> personas = personaFile.getPersonas();
            ArrayList arrayList = new ArrayList();
            for (Object obj : personas) {
                if (ID.matches(((Persona) obj).getId())) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = arrayList;
            String active = personaFile.getActive();
            if (active == null) {
                active = null;
                break;
            }
            ArrayList arrayList3 = arrayList2;
            if (!(arrayList3 instanceof Collection) || !arrayList3.isEmpty()) {
                Iterator it = arrayList3.iterator();
                do {
                    if (it.hasNext()) {
                    }
                } while (!Intrinsics.areEqual(((Persona) it.next()).getId(), active));
            }
            active = null;
            break;
            objM9749constructorimpl = Result.m9749constructorimpl(new Loaded(arrayList2, active));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9752exceptionOrNullimpl(objM9749constructorimpl) != null) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                PersonaStore personaStore2 = this;
                Result.m9749constructorimpl(Boolean.valueOf(this.file.renameTo(new File(this.dir, this.file.getName() + ".bad-" + System.currentTimeMillis()))));
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th2));
            }
            objM9749constructorimpl = new Loaded(CollectionsKt.emptyList(), null);
        }
        return (Loaded) objM9749constructorimpl;
    }

    /* JADX INFO: compiled from: PersonaStore.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/wangzan101/mika/settings/PersonaStore$Companion;", "", "<init>", "()V", "MAX_DESCRIPTION", "", "MAX_PERSONAS", "ID", "Lkotlin/text/Regex;", "isValidId", "", "id", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean isValidId(String id) {
            return id != null && PersonaStore.ID.matches(id);
        }
    }
}
