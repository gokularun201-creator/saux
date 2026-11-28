package com.wangzan101.mika.settings;

import com.wangzan101.mika.core.prompt.PersonaStyle;
import com.wangzan101.mika.core.prompt.PersonaStyle$$serializer;
import com.wangzan101.mika.core.screen.uistate.PageDialog;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: PersonaStore.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 >2\u00020\u0001:\u0002=>Bg\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012Bw\b\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u000b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0011\u0010\u0016J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\bHÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u000bHÆ\u0003J\t\u0010-\u001a\u00020\rHÆ\u0003J\t\u0010.\u001a\u00020\rHÆ\u0003J\t\u0010/\u001a\u00020\u0010HÆ\u0003Jm\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u0010HÆ\u0001J\u0013\u00101\u001a\u00020\u00102\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00103\u001a\u00020\u000bHÖ\u0001J\t\u00104\u001a\u00020\u0003HÖ\u0001J%\u00105\u001a\u0002062\u0006\u00107\u001a\u00020\u00002\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020;H\u0001¢\u0006\u0002\b<R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u000e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%¨\u0006?"}, d2 = {"Lcom/wangzan101/mika/settings/Persona;", "", "id", "", "name", "description", PageDialog.PROMPT, "style", "Lcom/wangzan101/mika/core/prompt/PersonaStyle;", "nickname", "revision", "", "createdAt", "", "updatedAt", "builtin", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/prompt/PersonaStyle;Ljava/lang/String;IJJZ)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/prompt/PersonaStyle;Ljava/lang/String;IJJZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getName", "getDescription", "getPrompt", "getStyle", "()Lcom/wangzan101/mika/core/prompt/PersonaStyle;", "getNickname", "getRevision", "()I", "getCreatedAt", "()J", "getUpdatedAt", "getBuiltin", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_release", "$serializer", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class Persona {
    private final boolean builtin;
    private final long createdAt;
    private final String description;
    private final String id;
    private final String name;
    private final String nickname;
    private final String prompt;
    private final int revision;
    private final PersonaStyle style;
    private final long updatedAt;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getBuiltin() {
        return this.builtin;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPrompt() {
        return this.prompt;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final PersonaStyle getStyle() {
        return this.style;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getNickname() {
        return this.nickname;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getRevision() {
        return this.revision;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final long getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final long getUpdatedAt() {
        return this.updatedAt;
    }

    public final Persona copy(String id, String name, String description, String prompt, PersonaStyle style, String nickname, int revision, long createdAt, long updatedAt, boolean builtin) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(prompt, "prompt");
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(nickname, "nickname");
        return new Persona(id, name, description, prompt, style, nickname, revision, createdAt, updatedAt, builtin);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Persona)) {
            return false;
        }
        Persona persona = (Persona) other;
        return Intrinsics.areEqual(this.id, persona.id) && Intrinsics.areEqual(this.name, persona.name) && Intrinsics.areEqual(this.description, persona.description) && Intrinsics.areEqual(this.prompt, persona.prompt) && Intrinsics.areEqual(this.style, persona.style) && Intrinsics.areEqual(this.nickname, persona.nickname) && this.revision == persona.revision && this.createdAt == persona.createdAt && this.updatedAt == persona.updatedAt && this.builtin == persona.builtin;
    }

    public int hashCode() {
        return (((((((((((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.description.hashCode()) * 31) + this.prompt.hashCode()) * 31) + this.style.hashCode()) * 31) + this.nickname.hashCode()) * 31) + Integer.hashCode(this.revision)) * 31) + Long.hashCode(this.createdAt)) * 31) + Long.hashCode(this.updatedAt)) * 31) + Boolean.hashCode(this.builtin);
    }

    public String toString() {
        return "Persona(id=" + this.id + ", name=" + this.name + ", description=" + this.description + ", prompt=" + this.prompt + ", style=" + this.style + ", nickname=" + this.nickname + ", revision=" + this.revision + ", createdAt=" + this.createdAt + ", updatedAt=" + this.updatedAt + ", builtin=" + this.builtin + ")";
    }

    /* JADX INFO: compiled from: PersonaStore.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/settings/Persona$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/settings/Persona;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<Persona> serializer() {
            return Persona$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ Persona(int i, String str, String str2, String str3, String str4, PersonaStyle personaStyle, String str5, int i2, long j, long j2, boolean z, SerializationConstructorMarker serializationConstructorMarker) {
        if (10 != (i & 10)) {
            PluginExceptionsKt.throwMissingFieldException(i, 10, Persona$$serializer.INSTANCE.getDescriptor());
        }
        this.id = (i & 1) == 0 ? UUID.randomUUID().toString() : str;
        this.name = str2;
        if ((i & 4) == 0) {
            this.description = "";
        } else {
            this.description = str3;
        }
        this.prompt = str4;
        if ((i & 16) == 0) {
            this.style = PersonaStyle.INSTANCE.getDEFAULT();
        } else {
            this.style = personaStyle;
        }
        if ((i & 32) == 0) {
            this.nickname = "";
        } else {
            this.nickname = str5;
        }
        if ((i & 64) == 0) {
            this.revision = 1;
        } else {
            this.revision = i2;
        }
        if ((i & 128) == 0) {
            this.createdAt = 0L;
        } else {
            this.createdAt = j;
        }
        if ((i & 256) == 0) {
            this.updatedAt = 0L;
        } else {
            this.updatedAt = j2;
        }
        if ((i & 512) == 0) {
            this.builtin = false;
        } else {
            this.builtin = z;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$app_release(Persona self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.id, UUID.randomUUID().toString())) {
            output.encodeStringElement(serialDesc, 0, self.id);
        }
        output.encodeStringElement(serialDesc, 1, self.name);
        if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.description, "")) {
            output.encodeStringElement(serialDesc, 2, self.description);
        }
        output.encodeStringElement(serialDesc, 3, self.prompt);
        if (output.shouldEncodeElementDefault(serialDesc, 4) || !Intrinsics.areEqual(self.style, PersonaStyle.INSTANCE.getDEFAULT())) {
            output.encodeSerializableElement(serialDesc, 4, PersonaStyle$$serializer.INSTANCE, self.style);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || !Intrinsics.areEqual(self.nickname, "")) {
            output.encodeStringElement(serialDesc, 5, self.nickname);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.revision != 1) {
            output.encodeIntElement(serialDesc, 6, self.revision);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.createdAt != 0) {
            output.encodeLongElement(serialDesc, 7, self.createdAt);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.updatedAt != 0) {
            output.encodeLongElement(serialDesc, 8, self.updatedAt);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || self.builtin) {
            output.encodeBooleanElement(serialDesc, 9, self.builtin);
        }
    }

    public Persona(String id, String name, String description, String prompt, PersonaStyle style, String nickname, int i, long j, long j2, boolean z) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(prompt, "prompt");
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(nickname, "nickname");
        this.id = id;
        this.name = name;
        this.description = description;
        this.prompt = prompt;
        this.style = style;
        this.nickname = nickname;
        this.revision = i;
        this.createdAt = j;
        this.updatedAt = j2;
        this.builtin = z;
    }

    public /* synthetic */ Persona(String str, String str2, String str3, String str4, PersonaStyle personaStyle, String str5, int i, long j, long j2, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? UUID.randomUUID().toString() : str, str2, (i2 & 4) != 0 ? "" : str3, str4, (i2 & 16) != 0 ? PersonaStyle.INSTANCE.getDEFAULT() : personaStyle, (i2 & 32) != 0 ? "" : str5, (i2 & 64) != 0 ? 1 : i, (i2 & 128) != 0 ? 0L : j, (i2 & 256) != 0 ? 0L : j2, (i2 & 512) != 0 ? false : z);
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getPrompt() {
        return this.prompt;
    }

    public final PersonaStyle getStyle() {
        return this.style;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public final int getRevision() {
        return this.revision;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final long getUpdatedAt() {
        return this.updatedAt;
    }

    public final boolean getBuiltin() {
        return this.builtin;
    }
}
