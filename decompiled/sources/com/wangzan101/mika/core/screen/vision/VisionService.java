package com.wangzan101.mika.core.screen.vision;

import androidx.core.view.MotionEventCompat;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.model.ChatModel;
import com.wangzan101.mika.core.model.ModelError;
import com.wangzan101.mika.core.model.Part;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.settings.ProviderStore;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VisionService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001'Bx\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012O\b\u0002\u0010\b\u001aI\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\t¢\u0006\u0004\b\u0011\u0010\u0012Bp\b\u0016\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012O\b\u0002\u0010\b\u001aI\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\t¢\u0006\u0004\b\u0011\u0010\u0014J,\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001f2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u0007H\u0086@¢\u0006\u0002\u0010$J,\u0010%\u001a\u00020&2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001f2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u0007H\u0086@¢\u0006\u0002\u0010$R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007X\u0082\u0004¢\u0006\u0002\n\u0000RU\u0010\b\u001aI\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001a\u001a\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006("}, d2 = {"Lcom/wangzan101/mika/core/screen/vision/VisionService;", "", ProviderStore.USE_MODEL, "Lcom/wangzan101/mika/core/model/ChatModel;", "ops", "Lcom/wangzan101/mika/core/screen/vision/ImageOps;", "fallbacks", "", "onModelSwitch", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", MainScreenWatch.KEY_FROM, "to", "Lcom/wangzan101/mika/core/model/ModelError;", "error", "", "<init>", "(Lcom/wangzan101/mika/core/model/ChatModel;Lcom/wangzan101/mika/core/screen/vision/ImageOps;Ljava/util/List;Lkotlin/jvm/functions/Function3;)V", "models", "(Ljava/util/List;Lcom/wangzan101/mika/core/screen/vision/ImageOps;Lkotlin/jvm/functions/Function3;)V", "getOps", "()Lcom/wangzan101/mika/core/screen/vision/ImageOps;", "chain", "getChain", "()Ljava/util/List;", "groundingVerified", "", "getGroundingVerified", "()Z", "ask", "", "system", "text", "images", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "askWithGrounding", "Lcom/wangzan101/mika/core/screen/vision/VisionService$Answer;", "Answer", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VisionService {
    private final List<ChatModel> chain;
    private final List<ChatModel> fallbacks;
    private final ChatModel model;
    private final Function3<ChatModel, ChatModel, ModelError, Unit> onModelSwitch;
    private final ImageOps ops;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.vision.VisionService$ask$1, reason: invalid class name */
    /* JADX INFO: compiled from: VisionService.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.vision.VisionService", f = "VisionService.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_12}, m = "ask", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VisionService.this.ask(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.vision.VisionService$askWithGrounding$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VisionService.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.vision.VisionService", f = "VisionService.kt", i = {0, 0, 0, 0}, l = {54}, m = "askWithGrounding", n = {"system", "messages", "candidate", "i"}, s = {"L$0", "L$1", "L$2", "I$0"})
    static final class C15051 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C15051(Continuation<? super C15051> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VisionService.this.askWithGrounding(null, null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public VisionService(ChatModel model, ImageOps ops, List<? extends ChatModel> fallbacks, Function3<? super ChatModel, ? super ChatModel, ? super ModelError, Unit> function3) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(ops, "ops");
        Intrinsics.checkNotNullParameter(fallbacks, "fallbacks");
        this.model = model;
        this.ops = ops;
        this.fallbacks = fallbacks;
        this.onModelSwitch = function3;
        this.chain = CollectionsKt.plus((Collection) CollectionsKt.listOf(model), (Iterable) fallbacks);
    }

    public final ImageOps getOps() {
        return this.ops;
    }

    public /* synthetic */ VisionService(ChatModel chatModel, ImageOps imageOps, List list, Function3 function3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(chatModel, imageOps, (i & 4) != 0 ? CollectionsKt.emptyList() : list, (i & 8) != 0 ? null : function3);
    }

    public /* synthetic */ VisionService(List list, ImageOps imageOps, Function3 function3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, imageOps, (i & 4) != 0 ? null : function3);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VisionService(List<? extends ChatModel> models, ImageOps ops, Function3<? super ChatModel, ? super ChatModel, ? super ModelError, Unit> function3) {
        this((ChatModel) CollectionsKt.first((List) models), ops, CollectionsKt.drop(models, 1), function3);
        Intrinsics.checkNotNullParameter(models, "models");
        Intrinsics.checkNotNullParameter(ops, "ops");
    }

    public final List<ChatModel> getChain() {
        return this.chain;
    }

    public final boolean getGroundingVerified() {
        List<ChatModel> list = this.chain;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (!((ChatModel) it.next()).getCapabilities().getGroundingVerified()) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: compiled from: VisionService.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/core/screen/vision/VisionService$Answer;", "", "text", "", "groundingVerified", "", "<init>", "(Ljava/lang/String;Z)V", "getText", "()Ljava/lang/String;", "getGroundingVerified", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Answer {
        private final boolean groundingVerified;
        private final String text;

        public static /* synthetic */ Answer copy$default(Answer answer, String str, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = answer.text;
            }
            if ((i & 2) != 0) {
                z = answer.groundingVerified;
            }
            return answer.copy(str, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getGroundingVerified() {
            return this.groundingVerified;
        }

        public final Answer copy(String text, boolean groundingVerified) {
            Intrinsics.checkNotNullParameter(text, "text");
            return new Answer(text, groundingVerified);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Answer)) {
                return false;
            }
            Answer answer = (Answer) other;
            return Intrinsics.areEqual(this.text, answer.text) && this.groundingVerified == answer.groundingVerified;
        }

        public int hashCode() {
            return (this.text.hashCode() * 31) + Boolean.hashCode(this.groundingVerified);
        }

        public String toString() {
            return "Answer(text=" + this.text + ", groundingVerified=" + this.groundingVerified + ")";
        }

        public Answer(String text, boolean z) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
            this.groundingVerified = z;
        }

        public final boolean getGroundingVerified() {
            return this.groundingVerified;
        }

        public final String getText() {
            return this.text;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object ask(String str, String str2, List<byte[]> list, Continuation<? super String> continuation) throws ModelError {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objAskWithGrounding = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objAskWithGrounding);
            anonymousClass1.label = 1;
            objAskWithGrounding = askWithGrounding(str, str2, list, anonymousClass1);
            if (objAskWithGrounding == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objAskWithGrounding);
        }
        return ((Answer) objAskWithGrounding).getText();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(4:24|54|25|(1:27)(1:28)) */
    /* JADX WARN: Code duplicated, block: B:24:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:27:0x00e3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:32:0x0105 A[Catch: ModelError -> 0x0043, TryCatch #1 {ModelError -> 0x0043, blocks: (B:12:0x003e, B:29:0x00ec, B:30:0x00ff, B:32:0x0105, B:34:0x010d, B:35:0x0111, B:37:0x0139, B:39:0x0147, B:40:0x014c), top: B:56:0x003e }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0139 A[Catch: ModelError -> 0x0043, TryCatch #1 {ModelError -> 0x0043, blocks: (B:12:0x003e, B:29:0x00ec, B:30:0x00ff, B:32:0x0105, B:34:0x010d, B:35:0x0111, B:37:0x0139, B:39:0x0147, B:40:0x014c), top: B:56:0x003e }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0147 A[Catch: ModelError -> 0x0043, TryCatch #1 {ModelError -> 0x0043, blocks: (B:12:0x003e, B:29:0x00ec, B:30:0x00ff, B:32:0x0105, B:34:0x010d, B:35:0x0111, B:37:0x0139, B:39:0x0147, B:40:0x014c), top: B:56:0x003e }] */
    /* JADX WARN: Code duplicated, block: B:49:0x016c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x016f  */
    /* JADX WARN: Code duplicated, block: B:57:0x010d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x00ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x014d, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x014e, code lost:
    
        r23 = r10;
        r10 = r9;
        r9 = r23;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x014e -> B:43:0x0153). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object askWithGrounding(java.lang.String r25, java.lang.String r26, java.util.List<byte[]> r27, kotlin.coroutines.Continuation<? super com.wangzan101.mika.core.screen.vision.VisionService.Answer> r28) throws com.wangzan101.mika.core.model.ModelError {
        /*
            Method dump skipped, instruction units count: 375
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.screen.vision.VisionService.askWithGrounding(java.lang.String, java.lang.String, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence askWithGrounding$lambda$2(Part.Text it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }
}
