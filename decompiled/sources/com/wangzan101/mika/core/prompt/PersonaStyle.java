package com.wangzan101.mika.core.prompt;

import androidx.core.app.NotificationCompat;
import androidx.webkit.Profile;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: PersonaStyle.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u0000 12\u00020\u0001:\u0004/012B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tBC\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000eJ\u0013\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0000¢\u0006\u0002\b\u001bJ\u0018\u0010\u001c\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00050\u001d0\u0019J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J1\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010#\u001a\u00020\u00162\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\u000bHÖ\u0001J\t\u0010&\u001a\u00020\u001aHÖ\u0001J%\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u00002\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-H\u0001¢\u0006\u0002\b.R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0015\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0017¨\u00063"}, d2 = {"Lcom/wangzan101/mika/core/prompt/PersonaStyle;", "", "base", "Lcom/wangzan101/mika/core/prompt/PersonaStyle$Base;", "emoji", "Lcom/wangzan101/mika/core/prompt/PersonaStyle$Level;", "length", NotificationCompat.CATEGORY_PROGRESS, "<init>", "(Lcom/wangzan101/mika/core/prompt/PersonaStyle$Base;Lcom/wangzan101/mika/core/prompt/PersonaStyle$Level;Lcom/wangzan101/mika/core/prompt/PersonaStyle$Level;Lcom/wangzan101/mika/core/prompt/PersonaStyle$Level;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/wangzan101/mika/core/prompt/PersonaStyle$Base;Lcom/wangzan101/mika/core/prompt/PersonaStyle$Level;Lcom/wangzan101/mika/core/prompt/PersonaStyle$Level;Lcom/wangzan101/mika/core/prompt/PersonaStyle$Level;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getBase", "()Lcom/wangzan101/mika/core/prompt/PersonaStyle$Base;", "getEmoji", "()Lcom/wangzan101/mika/core/prompt/PersonaStyle$Level;", "getLength", "getProgress", "isDefault", "", "()Z", "keys", "", "", "keys$core", "levels", "Lkotlin/Pair;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "Base", "Level", "Companion", "$serializer", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class PersonaStyle {
    private final Base base;
    private final Level emoji;
    private final Level length;
    private final Level progress;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.core.prompt.PersonaStyle$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PersonaStyle._childSerializers$_anonymous_();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.core.prompt.PersonaStyle$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PersonaStyle._childSerializers$_anonymous_$1();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.core.prompt.PersonaStyle$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PersonaStyle._childSerializers$_anonymous_$2();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.core.prompt.PersonaStyle$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PersonaStyle._childSerializers$_anonymous_$3();
        }
    })};
    private static final PersonaStyle DEFAULT = new PersonaStyle((Base) null, (Level) null, (Level) null, (Level) null, 15, (DefaultConstructorMarker) null);

    public PersonaStyle() {
        this((Base) null, (Level) null, (Level) null, (Level) null, 15, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return Base.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return Level.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
        return Level.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$3() {
        return Level.INSTANCE.serializer();
    }

    public static /* synthetic */ PersonaStyle copy$default(PersonaStyle personaStyle, Base base, Level level, Level level2, Level level3, int i, Object obj) {
        if ((i & 1) != 0) {
            base = personaStyle.base;
        }
        if ((i & 2) != 0) {
            level = personaStyle.emoji;
        }
        if ((i & 4) != 0) {
            level2 = personaStyle.length;
        }
        if ((i & 8) != 0) {
            level3 = personaStyle.progress;
        }
        return personaStyle.copy(base, level, level2, level3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Base getBase() {
        return this.base;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Level getEmoji() {
        return this.emoji;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Level getLength() {
        return this.length;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Level getProgress() {
        return this.progress;
    }

    public final PersonaStyle copy(Base base, Level emoji, Level length, Level progress) {
        Intrinsics.checkNotNullParameter(base, "base");
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        Intrinsics.checkNotNullParameter(length, "length");
        Intrinsics.checkNotNullParameter(progress, "progress");
        return new PersonaStyle(base, emoji, length, progress);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PersonaStyle)) {
            return false;
        }
        PersonaStyle personaStyle = (PersonaStyle) other;
        return this.base == personaStyle.base && this.emoji == personaStyle.emoji && this.length == personaStyle.length && this.progress == personaStyle.progress;
    }

    public int hashCode() {
        return (((((this.base.hashCode() * 31) + this.emoji.hashCode()) * 31) + this.length.hashCode()) * 31) + this.progress.hashCode();
    }

    public String toString() {
        return "PersonaStyle(base=" + this.base + ", emoji=" + this.emoji + ", length=" + this.length + ", progress=" + this.progress + ")";
    }

    public /* synthetic */ PersonaStyle(int i, Base base, Level level, Level level2, Level level3, SerializationConstructorMarker serializationConstructorMarker) {
        this.base = (i & 1) == 0 ? Base.Default : base;
        if ((i & 2) == 0) {
            this.emoji = Level.Default;
        } else {
            this.emoji = level;
        }
        if ((i & 4) == 0) {
            this.length = Level.Default;
        } else {
            this.length = level2;
        }
        if ((i & 8) == 0) {
            this.progress = Level.Default;
        } else {
            this.progress = level3;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(PersonaStyle self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.base != Base.Default) {
            output.encodeSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.base);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.emoji != Level.Default) {
            output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.emoji);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.length != Level.Default) {
            output.encodeSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.length);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 3) && self.progress == Level.Default) {
            return;
        }
        output.encodeSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.progress);
    }

    public PersonaStyle(Base base, Level emoji, Level length, Level progress) {
        Intrinsics.checkNotNullParameter(base, "base");
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        Intrinsics.checkNotNullParameter(length, "length");
        Intrinsics.checkNotNullParameter(progress, "progress");
        this.base = base;
        this.emoji = emoji;
        this.length = length;
        this.progress = progress;
    }

    public /* synthetic */ PersonaStyle(Base base, Level level, Level level2, Level level3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? Base.Default : base, (i & 2) != 0 ? Level.Default : level, (i & 4) != 0 ? Level.Default : level2, (i & 8) != 0 ? Level.Default : level3);
    }

    public final Base getBase() {
        return this.base;
    }

    public final Level getEmoji() {
        return this.emoji;
    }

    public final Level getLength() {
        return this.length;
    }

    public final Level getProgress() {
        return this.progress;
    }

    /* JADX INFO: compiled from: PersonaStyle.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0087\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\r"}, d2 = {"Lcom/wangzan101/mika/core/prompt/PersonaStyle$Base;", "", "wire", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getWire", "()Ljava/lang/String;", Profile.DEFAULT_PROFILE_NAME, "Crisp", "Warm", "Playful", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Serializable
    public enum Base {
        Default("default"),
        Crisp("crisp"),
        Warm("warm"),
        Playful("playful");

        private final String wire;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.core.prompt.PersonaStyle$Base$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PersonaStyle.Base._init_$_anonymous_();
            }
        });

        public static EnumEntries<Base> getEntries() {
            return $ENTRIES;
        }

        /* JADX INFO: compiled from: PersonaStyle.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/core/prompt/PersonaStyle$Base$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/core/prompt/PersonaStyle$Base;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private final /* synthetic */ KSerializer get$cachedSerializer() {
                return (KSerializer) Base.$cachedSerializer$delegate.getValue();
            }

            public final KSerializer<Base> serializer() {
                return get$cachedSerializer();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return EnumsKt.createAnnotatedEnumSerializer("com.wangzan101.mika.core.prompt.PersonaStyle.Base", values(), new String[]{"default", "crisp", "warm", "playful"}, new Annotation[][]{null, null, null, null}, null);
        }

        Base(String str) {
            this.wire = str;
        }

        public final String getWire() {
            return this.wire;
        }
    }

    /* JADX INFO: compiled from: PersonaStyle.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0087\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/core/prompt/PersonaStyle$Level;", "", "wire", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getWire", "()Ljava/lang/String;", "Less", Profile.DEFAULT_PROFILE_NAME, "More", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Serializable
    public enum Level {
        Less("less"),
        Default("default"),
        More("more");

        private final String wire;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.core.prompt.PersonaStyle$Level$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PersonaStyle.Level._init_$_anonymous_();
            }
        });

        public static EnumEntries<Level> getEntries() {
            return $ENTRIES;
        }

        /* JADX INFO: compiled from: PersonaStyle.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/core/prompt/PersonaStyle$Level$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/core/prompt/PersonaStyle$Level;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private final /* synthetic */ KSerializer get$cachedSerializer() {
                return (KSerializer) Level.$cachedSerializer$delegate.getValue();
            }

            public final KSerializer<Level> serializer() {
                return get$cachedSerializer();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return EnumsKt.createAnnotatedEnumSerializer("com.wangzan101.mika.core.prompt.PersonaStyle.Level", values(), new String[]{"less", "default", "more"}, new Annotation[][]{null, null, null}, null);
        }

        Level(String str) {
            this.wire = str;
        }

        public final String getWire() {
            return this.wire;
        }
    }

    public final boolean isDefault() {
        return Intrinsics.areEqual(this, DEFAULT);
    }

    public final List<String> keys$core() {
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        if (this.base != Base.Default) {
            listCreateListBuilder.add("base." + this.base.getWire());
        }
        for (Pair<String, Level> pair : levels()) {
            String strComponent1 = pair.component1();
            Level levelComponent2 = pair.component2();
            if (levelComponent2 != Level.Default) {
                listCreateListBuilder.add(strComponent1 + "." + levelComponent2.getWire());
            }
        }
        return CollectionsKt.build(listCreateListBuilder);
    }

    public final List<Pair<String, Level>> levels() {
        return CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to("emoji", this.emoji), TuplesKt.to("length", this.length), TuplesKt.to(NotificationCompat.CATEGORY_PROGRESS, this.progress)});
    }

    /* JADX INFO: compiled from: PersonaStyle.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/core/prompt/PersonaStyle$Companion;", "", "<init>", "()V", "DEFAULT", "Lcom/wangzan101/mika/core/prompt/PersonaStyle;", "getDEFAULT", "()Lcom/wangzan101/mika/core/prompt/PersonaStyle;", "serializer", "Lkotlinx/serialization/KSerializer;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<PersonaStyle> serializer() {
            return PersonaStyle$$serializer.INSTANCE;
        }

        public final PersonaStyle getDEFAULT() {
            return PersonaStyle.DEFAULT;
        }
    }
}
