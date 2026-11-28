package com.wangzan101.mika.core.model;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.InterfacesKt;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SealedClassSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.Transient;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: Messages.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 /2\u00020\u0001:\u0002./B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fB?\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u000b\u0010\u0011J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\bHÆ\u0003J\t\u0010\u001f\u001a\u00020\nHÆ\u0003J7\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010!\u001a\u00020\n2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020\u000eHÖ\u0001J\t\u0010$\u001a\u00020%HÖ\u0001J%\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u00002\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,H\u0001¢\u0006\u0002\b-R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u00060"}, d2 = {"Lcom/wangzan101/mika/core/model/Message;", "", InterfacesKt.DESCRIBED_ROLE, "Lcom/wangzan101/mika/core/model/Role;", "parts", "", "Lcom/wangzan101/mika/core/model/Part;", "author", "Lcom/wangzan101/mika/core/model/Author;", "uncached", "", "<init>", "(Lcom/wangzan101/mika/core/model/Role;Ljava/util/List;Lcom/wangzan101/mika/core/model/Author;Z)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/wangzan101/mika/core/model/Role;Ljava/util/List;Lcom/wangzan101/mika/core/model/Author;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getRole", "()Lcom/wangzan101/mika/core/model/Role;", "getParts", "()Ljava/util/List;", "getAuthor", "()Lcom/wangzan101/mika/core/model/Author;", "getUncached$annotations", "()V", "getUncached", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class Message {
    private final Author author;
    private final List<Part> parts;
    private final Role role;
    private final boolean uncached;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.core.model.Message$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Message._childSerializers$_anonymous_();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.core.model.Message$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Message._childSerializers$_anonymous_$0();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.core.model.Message$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Message._childSerializers$_anonymous_$1();
        }
    })};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return Role.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new ArrayListSerializer(new SealedClassSerializer("com.wangzan101.mika.core.model.Part", Reflection.getOrCreateKotlinClass(Part.class), new KClass[]{Reflection.getOrCreateKotlinClass(Part.Image.class), Reflection.getOrCreateKotlinClass(Part.Text.class), Reflection.getOrCreateKotlinClass(Part.Thinking.class), Reflection.getOrCreateKotlinClass(Part.ToolCall.class), Reflection.getOrCreateKotlinClass(Part.ToolResult.class)}, new KSerializer[]{Part$Image$$serializer.INSTANCE, Part$Text$$serializer.INSTANCE, Part$Thinking$$serializer.INSTANCE, Part$ToolCall$$serializer.INSTANCE, Part$ToolResult$$serializer.INSTANCE}, new Annotation[0]));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return Author.INSTANCE.serializer();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Message copy$default(Message message, Role role, List list, Author author, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            role = message.role;
        }
        if ((i & 2) != 0) {
            list = message.parts;
        }
        if ((i & 4) != 0) {
            author = message.author;
        }
        if ((i & 8) != 0) {
            z = message.uncached;
        }
        return message.copy(role, list, author, z);
    }

    @Transient
    public static /* synthetic */ void getUncached$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Role getRole() {
        return this.role;
    }

    public final List<Part> component2() {
        return this.parts;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Author getAuthor() {
        return this.author;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getUncached() {
        return this.uncached;
    }

    public final Message copy(Role role, List<? extends Part> parts, Author author, boolean uncached) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(parts, "parts");
        Intrinsics.checkNotNullParameter(author, "author");
        return new Message(role, parts, author, uncached);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Message)) {
            return false;
        }
        Message message = (Message) other;
        return this.role == message.role && Intrinsics.areEqual(this.parts, message.parts) && this.author == message.author && this.uncached == message.uncached;
    }

    public int hashCode() {
        return (((((this.role.hashCode() * 31) + this.parts.hashCode()) * 31) + this.author.hashCode()) * 31) + Boolean.hashCode(this.uncached);
    }

    public String toString() {
        return "Message(role=" + this.role + ", parts=" + this.parts + ", author=" + this.author + ", uncached=" + this.uncached + ")";
    }

    /* JADX INFO: compiled from: Messages.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/core/model/Message$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/core/model/Message;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<Message> serializer() {
            return Message$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ Message(int i, Role role, List list, Author author, SerializationConstructorMarker serializationConstructorMarker) {
        if (7 != (i & 7)) {
            PluginExceptionsKt.throwMissingFieldException(i, 7, Message$$serializer.INSTANCE.getDescriptor());
        }
        this.role = role;
        this.parts = list;
        this.author = author;
        this.uncached = false;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(Message self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.role);
        output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.parts);
        output.encodeSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.author);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Message(Role role, List<? extends Part> parts, Author author, boolean z) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(parts, "parts");
        Intrinsics.checkNotNullParameter(author, "author");
        this.role = role;
        this.parts = parts;
        this.author = author;
        this.uncached = z;
    }

    public /* synthetic */ Message(Role role, List list, Author author, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(role, list, author, (i & 8) != 0 ? false : z);
    }

    public final Role getRole() {
        return this.role;
    }

    public final List<Part> getParts() {
        return this.parts;
    }

    public final Author getAuthor() {
        return this.author;
    }

    public final boolean getUncached() {
        return this.uncached;
    }
}
