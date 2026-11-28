package com.wangzan101.mika.core.model.usage;

import com.wangzan101.mika.core.agent.ContextBuilder;
import com.wangzan101.mika.core.agent.ContextKind;
import com.wangzan101.mika.core.agent.TokenEstimate;
import com.wangzan101.mika.core.model.Author;
import com.wangzan101.mika.core.model.Message;
import com.wangzan101.mika.core.model.Part;
import com.wangzan101.mika.core.model.Role;
import com.wangzan101.mika.core.model.ToolSpec;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.PageDialog;
import com.wangzan101.mika.settings.ProviderStore;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: ConversationUsage.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 62\u00020\u0001:\u000267BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000eB]\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u0005\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\b\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\r\u0010\u0012J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\bHÆ\u0003J\t\u0010$\u001a\u00020\bHÆ\u0003J\t\u0010%\u001a\u00020\bHÆ\u0003J\t\u0010&\u001a\u00020\bHÆ\u0003J\t\u0010'\u001a\u00020\bHÆ\u0003JY\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\bHÆ\u0001J\u0013\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020\u0005HÖ\u0001J\t\u0010-\u001a\u00020\u0003HÖ\u0001J%\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\u00002\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u000204H\u0001¢\u0006\u0002\b5R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0011\u0010\f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u0011\u0010\u001e\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0019¨\u00068"}, d2 = {"Lcom/wangzan101/mika/core/model/usage/RequestComposition;", "", ProviderStore.USE_MODEL, "", "step", "", "window", "instructions", "", "dialogue", "references", "toolsAndMedia", "runtime", "<init>", "(Ljava/lang/String;IIJJJJJ)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;IIJJJJJLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getModel", "()Ljava/lang/String;", "getStep", "()I", "getWindow", "getInstructions", "()J", "getDialogue", "getReferences", "getToolsAndMedia", "getRuntime", "total", "getTotal", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "Companion", "$serializer", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class RequestComposition {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final long dialogue;
    private final long instructions;
    private final String model;
    private final long references;
    private final long runtime;
    private final int step;
    private final long toolsAndMedia;
    private final int window;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getModel() {
        return this.model;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getStep() {
        return this.step;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getWindow() {
        return this.window;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getInstructions() {
        return this.instructions;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getDialogue() {
        return this.dialogue;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getReferences() {
        return this.references;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final long getToolsAndMedia() {
        return this.toolsAndMedia;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final long getRuntime() {
        return this.runtime;
    }

    public final RequestComposition copy(String model, int step, int window, long instructions, long dialogue, long references, long toolsAndMedia, long runtime) {
        Intrinsics.checkNotNullParameter(model, "model");
        return new RequestComposition(model, step, window, instructions, dialogue, references, toolsAndMedia, runtime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RequestComposition)) {
            return false;
        }
        RequestComposition requestComposition = (RequestComposition) other;
        return Intrinsics.areEqual(this.model, requestComposition.model) && this.step == requestComposition.step && this.window == requestComposition.window && this.instructions == requestComposition.instructions && this.dialogue == requestComposition.dialogue && this.references == requestComposition.references && this.toolsAndMedia == requestComposition.toolsAndMedia && this.runtime == requestComposition.runtime;
    }

    public int hashCode() {
        return (((((((((((((this.model.hashCode() * 31) + Integer.hashCode(this.step)) * 31) + Integer.hashCode(this.window)) * 31) + Long.hashCode(this.instructions)) * 31) + Long.hashCode(this.dialogue)) * 31) + Long.hashCode(this.references)) * 31) + Long.hashCode(this.toolsAndMedia)) * 31) + Long.hashCode(this.runtime);
    }

    public String toString() {
        return "RequestComposition(model=" + this.model + ", step=" + this.step + ", window=" + this.window + ", instructions=" + this.instructions + ", dialogue=" + this.dialogue + ", references=" + this.references + ", toolsAndMedia=" + this.toolsAndMedia + ", runtime=" + this.runtime + ")";
    }

    public /* synthetic */ RequestComposition(int i, String str, int i2, int i3, long j, long j2, long j3, long j4, long j5, SerializationConstructorMarker serializationConstructorMarker) {
        if (255 != (i & 255)) {
            PluginExceptionsKt.throwMissingFieldException(i, 255, RequestComposition$$serializer.INSTANCE.getDescriptor());
        }
        this.model = str;
        this.step = i2;
        this.window = i3;
        this.instructions = j;
        this.dialogue = j2;
        this.references = j3;
        this.toolsAndMedia = j4;
        this.runtime = j5;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(RequestComposition self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.model);
        output.encodeIntElement(serialDesc, 1, self.step);
        output.encodeIntElement(serialDesc, 2, self.window);
        output.encodeLongElement(serialDesc, 3, self.instructions);
        output.encodeLongElement(serialDesc, 4, self.dialogue);
        output.encodeLongElement(serialDesc, 5, self.references);
        output.encodeLongElement(serialDesc, 6, self.toolsAndMedia);
        output.encodeLongElement(serialDesc, 7, self.runtime);
    }

    public RequestComposition(String model, int i, int i2, long j, long j2, long j3, long j4, long j5) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.model = model;
        this.step = i;
        this.window = i2;
        this.instructions = j;
        this.dialogue = j2;
        this.references = j3;
        this.toolsAndMedia = j4;
        this.runtime = j5;
    }

    public final String getModel() {
        return this.model;
    }

    public final int getStep() {
        return this.step;
    }

    public final int getWindow() {
        return this.window;
    }

    public final long getDialogue() {
        return this.dialogue;
    }

    public final long getInstructions() {
        return this.instructions;
    }

    public final long getReferences() {
        return this.references;
    }

    public final long getRuntime() {
        return this.runtime;
    }

    public final long getToolsAndMedia() {
        return this.toolsAndMedia;
    }

    public final long getTotal() {
        return this.instructions + this.dialogue + this.references + this.toolsAndMedia + this.runtime;
    }

    /* JADX INFO: compiled from: ConversationUsage.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JB\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00072\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\rJ\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u0012¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/core/model/usage/RequestComposition$Companion;", "", "<init>", "()V", "estimate", "Lcom/wangzan101/mika/core/model/usage/RequestComposition;", ProviderStore.USE_MODEL, "", "step", "", "window", PageDialog.PROMPT, "tools", "", "Lcom/wangzan101/mika/core/model/ToolSpec;", "messages", "Lcom/wangzan101/mika/core/model/Message;", "serializer", "Lkotlinx/serialization/KSerializer;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: ConversationUsage.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;
            public static final /* synthetic */ int[] $EnumSwitchMapping$1;

            static {
                int[] iArr = new int[Role.values().length];
                try {
                    iArr[Role.System.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Role.Tool.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
                int[] iArr2 = new int[ContextKind.values().length];
                try {
                    iArr2[ContextKind.Memory.ordinal()] = 1;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr2[ContextKind.AppKnowledge.ordinal()] = 2;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr2[ContextKind.SiteKnowledge.ordinal()] = 3;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr2[ContextKind.SkillsIndex.ordinal()] = 4;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr2[ContextKind.ScreenMap.ordinal()] = 5;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr2[ContextKind.UserScreen.ordinal()] = 6;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr2[ContextKind.Notice.ordinal()] = 7;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr2[ContextKind.Channel.ordinal()] = 8;
                } catch (NoSuchFieldError unused10) {
                }
                try {
                    iArr2[ContextKind.RuntimeState.ordinal()] = 9;
                } catch (NoSuchFieldError unused11) {
                }
                try {
                    iArr2[ContextKind.Observed.ordinal()] = 10;
                } catch (NoSuchFieldError unused12) {
                }
                try {
                    iArr2[ContextKind.DeskNote.ordinal()] = 11;
                } catch (NoSuchFieldError unused13) {
                }
                try {
                    iArr2[ContextKind.PriorTurns.ordinal()] = 12;
                } catch (NoSuchFieldError unused14) {
                }
                $EnumSwitchMapping$1 = iArr2;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<RequestComposition> serializer() {
            return RequestComposition$$serializer.INSTANCE;
        }

        /* JADX WARN: Code duplicated, block: B:46:0x0144  */
        /* JADX WARN: Code duplicated, block: B:48:0x014a  */
        public final RequestComposition estimate(String model, int step, int window, String prompt, List<ToolSpec> tools, List<Message> messages) {
            int iImage;
            long jOf;
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(prompt, "prompt");
            Intrinsics.checkNotNullParameter(tools, "tools");
            Intrinsics.checkNotNullParameter(messages, "messages");
            long jOf2 = TokenEstimate.INSTANCE.of(prompt);
            long jOf3 = 0;
            for (ToolSpec toolSpec : tools) {
                jOf3 += (long) TokenEstimate.INSTANCE.of(toolSpec.getName() + toolSpec.getDescription() + toolSpec.getParametersJsonSchema());
            }
            Iterator<Message> it = messages.iterator();
            long jOf4 = 0;
            long j = 0;
            long j2 = 0;
            long j3 = 0;
            long j4 = jOf2 + jOf3;
            while (it.hasNext()) {
                Message next = it.next();
                Iterator<Part> it2 = next.getParts().iterator();
                while (it2.hasNext()) {
                    Part next2 = it2.next();
                    if (!(next2 instanceof Part.Image)) {
                        if (!(next2 instanceof Part.ToolResult)) {
                            if (!(next2 instanceof Part.ToolCall)) {
                                if (!(next2 instanceof Part.Thinking)) {
                                    if (!(next2 instanceof Part.Text)) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    Part.Text text = (Part.Text) next2;
                                    Iterator<Message> it3 = it;
                                    int iOf = TokenEstimate.INSTANCE.of(text.getText());
                                    ContextKind contextKindKindOf = ContextBuilder.INSTANCE.kindOf(text.getText());
                                    Iterator<Part> it4 = it2;
                                    if ((next.getRole() != Role.User || next.getAuthor() != Author.Mika) && (contextKindKindOf != ContextKind.RuntimeState || next2 != CollectionsKt.last((List) next.getParts()) || next.getParts().size() <= 1)) {
                                        contextKindKindOf = null;
                                    }
                                    switch (contextKindKindOf == null ? -1 : WhenMappings.$EnumSwitchMapping$1[contextKindKindOf.ordinal()]) {
                                        case -1:
                                            int i = WhenMappings.$EnumSwitchMapping$0[next.getRole().ordinal()];
                                            if (i == 1) {
                                                j4 += (long) iOf;
                                            } else if (i != 2) {
                                                jOf4 += (long) iOf;
                                            } else {
                                                j2 += (long) iOf;
                                            }
                                            it = it3;
                                            it2 = it4;
                                            break;
                                        case 0:
                                        default:
                                            throw new NoWhenBranchMatchedException();
                                        case 1:
                                        case 2:
                                        case 3:
                                        case 4:
                                        case 5:
                                            j += (long) iOf;
                                            it = it3;
                                            it2 = it4;
                                            break;
                                        case 6:
                                            j2 += (long) iOf;
                                            it = it3;
                                            it2 = it4;
                                            break;
                                        case 7:
                                        case 8:
                                        case 9:
                                        case 10:
                                        case 11:
                                            j3 += (long) iOf;
                                            it = it3;
                                            it2 = it4;
                                            break;
                                        case 12:
                                            jOf4 += (long) iOf;
                                            it = it3;
                                            it2 = it4;
                                            break;
                                    }
                                } else {
                                    jOf4 += (long) TokenEstimate.INSTANCE.of(((Part.Thinking) next2).getText());
                                }
                            } else {
                                Part.ToolCall toolCall = (Part.ToolCall) next2;
                                jOf = TokenEstimate.INSTANCE.of(toolCall.getName()) + TokenEstimate.INSTANCE.of(toolCall.getArgsJson());
                                j2 += jOf;
                            }
                        } else {
                            iImage = TokenEstimate.INSTANCE.of(((Part.ToolResult) next2).getContent());
                        }
                    } else {
                        Part.Image image = (Part.Image) next2;
                        iImage = TokenEstimate.INSTANCE.image(image.getWidth(), image.getHeight());
                    }
                    jOf = iImage;
                    j2 += jOf;
                }
            }
            return new RequestComposition(model, step, window, j4, jOf4, j, j2, j3);
        }
    }
}
