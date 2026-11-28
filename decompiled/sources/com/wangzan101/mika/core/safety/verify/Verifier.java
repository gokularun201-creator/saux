package com.wangzan101.mika.core.safety.verify;

import androidx.core.os.EnvironmentCompat;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.model.Author;
import com.wangzan101.mika.core.model.ChatModel;
import com.wangzan101.mika.core.model.Message;
import com.wangzan101.mika.core.model.ModelJson;
import com.wangzan101.mika.core.model.Part;
import com.wangzan101.mika.core.model.Role;
import com.wangzan101.mika.core.prompt.Prompts;
import com.wangzan101.mika.core.screen.observation.Observation;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.vision.ImageOps;
import com.wangzan101.mika.core.screen.vision.ModelImage;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: Verifier.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u000b\u0018\u0000 -2\u00020\u0001:\u0002,-B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ>\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00152\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00100\u0017H\u0086@¢\u0006\u0002\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0010H\u0002Jd\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00152\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00172\u0006\u0010 \u001a\u00020!2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00100\u00172\b\u0010\"\u001a\u0004\u0018\u00010#H\u0082@¢\u0006\u0002\u0010$J\u0010\u0010%\u001a\u00020\u00152\u0006\u0010&\u001a\u00020\u0015H\u0002J\u001c\u0010'\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00172\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001f0\u0017H\u0002JD\u0010)\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010*\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010&\u001a\u00020\u00152\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00172\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00100\u0017H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006."}, d2 = {"Lcom/wangzan101/mika/core/safety/verify/Verifier;", "", "textModel", "Lcom/wangzan101/mika/core/model/ChatModel;", "visionModel", "ops", "Lcom/wangzan101/mika/core/screen/vision/ImageOps;", "<init>", "(Lcom/wangzan101/mika/core/model/ChatModel;Lcom/wangzan101/mika/core/model/ChatModel;Lcom/wangzan101/mika/core/screen/vision/ImageOps;)V", "wantsImage", "", "getWantsImage", "()Z", "verify", "Lcom/wangzan101/mika/core/safety/verify/Verification;", TaskService.EXTRA_GOAL, "", "criteria", "Lcom/wangzan101/mika/core/safety/verify/Criteria;", TaskService.EXTRA_ANSWER, "evidence", "Lcom/wangzan101/mika/core/safety/verify/Evidence;", "earlierGoals", "", "(Ljava/lang/String;Lcom/wangzan101/mika/core/safety/verify/Criteria;Ljava/lang/String;Lcom/wangzan101/mika/core/safety/verify/Evidence;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cannot", HelperHandoff.KEY_REASON, "ask", "Lcom/wangzan101/mika/core/safety/verify/Verifier$Asked;", ProviderStore.USE_MODEL, "chosen", "Lcom/wangzan101/mika/core/screen/observation/Observation;", "budget", "", "image", "", "(Lcom/wangzan101/mika/core/model/ChatModel;Ljava/lang/String;Lcom/wangzan101/mika/core/safety/verify/Criteria;Ljava/lang/String;Lcom/wangzan101/mika/core/safety/verify/Evidence;Ljava/util/List;ILjava/util/List;[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "trimmed", "e", "trimmedFresh", "fresh", "request", "c", "shown", "Asked", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Verifier {
    public static final String FAIL_WITHOUT_REASON = "核查器认为没有做成,但没有指出哪条标准没满足";
    public static final String FOLLOW_UP_UNCLEAR = "这是接着上文的追问,没能列出具体标准,核查判不准";
    private static final int FRESH_CHARS = 4000;
    public static final String IMAGE = "image";
    public static final long MAX_TIMEOUT_MS = 150000;
    public static final String NOTHING_READ = "本次任务没有打开 App,也没有读到任何材料";
    public static final String NOT_EVERY_CRITERION = "核查器没有逐条核对每一条标准";
    public static final String NOT_IN_READS = "回答的依据在读到的界面、网页或命令输出里都找不到";
    private static final long PER_IMAGE_MS = 20000;
    private static final long PER_KB_MS = 1000;
    public static final long TIMEOUT_MS = 60000;
    private static final int TRIM_ACTIONS = 10;
    private static final int TRIM_CHARS = 3000;
    private static final int TRIM_EXCERPT_CHARS = 3000;
    private static final int TRIM_FRESH_CHARS = 6000;
    public static final String TRUNCATED = "回答依据的是屏上被截断的文字(以…结尾),只看到了一部分,没能完整核实";
    private final ImageOps ops;
    private final ChatModel textModel;
    private final ChatModel visionModel;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Set<String> STATUSES = SetsKt.setOf((Object[]) new String[]{"met", "unmet", EnvironmentCompat.MEDIA_UNKNOWN});
    private static final Lazy<String> PROMPT$delegate = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.core.safety.verify.Verifier$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Verifier.PROMPT_delegate$lambda$17();
        }
    });

    /* JADX INFO: compiled from: Verifier.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Verdict.values().length];
            try {
                iArr[Verdict.Pass.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Verdict.Fail.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Verdict.CannotVerify.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.safety.verify.Verifier$ask$1, reason: invalid class name */
    /* JADX INFO: compiled from: Verifier.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.safety.verify.Verifier", f = "Verifier.kt", i = {0}, l = {164}, m = "ask", n = {"unparsed"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Verifier.this.ask(null, null, null, null, null, null, 0, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.safety.verify.Verifier$verify$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Verifier.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.safety.verify.Verifier", f = "Verifier.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1}, l = {124, 128}, m = "verify", n = {TaskService.EXTRA_GOAL, "criteria", TaskService.EXTRA_ANSWER, "evidence", "earlierGoals", "chosen", "reads", "image", ProviderStore.USE_MODEL, TaskService.EXTRA_GOAL, "criteria", TaskService.EXTRA_ANSWER, "evidence", "earlierGoals", "reads", "image"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6"})
    static final class C14341 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        int label;
        /* synthetic */ Object result;

        C14341(Continuation<? super C14341> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Verifier.this.verify(null, null, null, null, null, this);
        }
    }

    public Verifier(ChatModel textModel, ChatModel chatModel, ImageOps imageOps) {
        Intrinsics.checkNotNullParameter(textModel, "textModel");
        this.textModel = textModel;
        this.visionModel = chatModel;
        this.ops = imageOps;
    }

    public /* synthetic */ Verifier(ChatModel chatModel, ChatModel chatModel2, ImageOps imageOps, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(chatModel, chatModel2, (i & 4) != 0 ? null : imageOps);
    }

    public final boolean getWantsImage() {
        return this.visionModel != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object verify$default(Verifier verifier, String str, Criteria criteria, String str2, Evidence evidence, List list, Continuation continuation, int i, Object obj) {
        if ((i & 16) != 0) {
            list = CollectionsKt.emptyList();
        }
        return verifier.verify(str, criteria, str2, evidence, list, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:52:0x018f  */
    /* JADX WARN: Code duplicated, block: B:55:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:57:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:60:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:62:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:69:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:70:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:72:0x020f  */
    /* JADX WARN: Code duplicated, block: B:73:0x0224  */
    /* JADX WARN: Code duplicated, block: B:76:0x022b  */
    /* JADX WARN: Code duplicated, block: B:79:0x0230  */
    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    /* JADX WARN: Code duplicated, block: B:82:0x0249  */
    /* JADX WARN: Code duplicated, block: B:84:0x024d  */
    /* JADX WARN: Code duplicated, block: B:86:0x0258  */
    /* JADX WARN: Code duplicated, block: B:88:0x0260  */
    /* JADX WARN: Code duplicated, block: B:90:0x0267  */
    /* JADX WARN: Code duplicated, block: B:95:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:? A[RETURN, SYNTHETIC] */
    public final Object verify(String str, Criteria criteria, String str2, Evidence evidence, List<String> list, Continuation<? super Verification> continuation) {
        C14341 c14341;
        ChatModel chatModel;
        List<Observation> list2;
        Object obj;
        List<String> list3;
        String str3;
        Evidence evidence2;
        ChatModel chatModel2;
        byte[] bArr;
        List<String> list4;
        String str4;
        Criteria criteria2;
        Criteria criteria3;
        String str5;
        List<String> list5;
        byte[] bArr2;
        List<String> list6;
        Evidence evidence3;
        String str6;
        Verification v;
        int i;
        Asked asked;
        if (continuation instanceof C14341) {
            c14341 = (C14341) continuation;
            if ((c14341.label & Integer.MIN_VALUE) != 0) {
                c14341.label -= Integer.MIN_VALUE;
            } else {
                c14341 = new C14341(continuation);
            }
        } else {
            c14341 = new C14341(continuation);
        }
        C14341 c14342 = c14341;
        Object objAsk = c14342.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c14342.label;
        if (i2 != 0) {
            if (i2 == 1) {
                chatModel2 = (ChatModel) c14342.L$8;
                byte[] bArr3 = (byte[]) c14342.L$7;
                List<String> list7 = (List) c14342.L$6;
                List<Observation> list8 = (List) c14342.L$5;
                List<String> list9 = (List) c14342.L$4;
                Evidence evidence4 = (Evidence) c14342.L$3;
                String str7 = (String) c14342.L$2;
                criteria2 = (Criteria) c14342.L$1;
                str4 = (String) c14342.L$0;
                ResultKt.throwOnFailure(objAsk);
                bArr = bArr3;
                list2 = list8;
                list3 = list9;
                evidence2 = evidence4;
                list4 = list7;
                obj = coroutine_suspended;
                str3 = str7;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bArr2 = (byte[]) c14342.L$6;
                list6 = (List) c14342.L$5;
                list5 = (List) c14342.L$4;
                evidence3 = (Evidence) c14342.L$3;
                str6 = (String) c14342.L$2;
                criteria3 = (Criteria) c14342.L$1;
                str5 = (String) c14342.L$0;
                ResultKt.throwOnFailure(objAsk);
            }
            asked = (Asked) objAsk;
            if (asked instanceof Asked.Done) {
                if (asked instanceof Asked.Failed) {
                    return cannot(((Asked.Failed) asked).getReason());
                }
                if (Intrinsics.areEqual(asked, Asked.TimedOut.INSTANCE)) {
                    return cannot("核查超时");
                }
                throw new NoWhenBranchMatchedException();
            }
            v = ((Asked.Done) asked).getV();
            bArr = bArr2;
            evidence2 = evidence3;
            str3 = str6;
            criteria2 = criteria3;
            str4 = str5;
            list3 = list5;
            i = WhenMappings.$EnumSwitchMapping$0[v.getVerdict().ordinal()];
            if (i != 1) {
                if (v.getChecks().size() < criteria2.getItems().size()) {
                    return Verification.copy$default(v, Verdict.CannotVerify, null, NOT_EVERY_CRITERION, null, null, 26, null);
                }
                if (evidence2.getNothingRead()) {
                    return v;
                }
                return INSTANCE.backstop$core(v, str4, str3, list6, bArr != null, evidence2.getToday());
            }
            if (i != 2) {
                if (i == 3) {
                    return v;
                }
                throw new NoWhenBranchMatchedException();
            }
            if (!criteria2.getFallback() && !list3.isEmpty()) {
                return Verification.copy$default(v, Verdict.CannotVerify, null, FOLLOW_UP_UNCLEAR, null, null, 26, null);
            }
            if (StringsKt.isBlank(v.getReason())) {
                return Verification.copy$default(v, null, null, FAIL_WITHOUT_REASON, null, null, 27, null);
            }
            return v;
        }
        ResultKt.throwOnFailure(objAsk);
        List<Observation> listForAnswer = evidence.getLedger().forAnswer(str, str2);
        List<String> listSources = evidence.sources(listForAnswer);
        if (evidence.getProtected() && listSources.isEmpty()) {
            return cannot("结果页受系统防截屏保护,看不到画面,没法核实");
        }
        byte[] freshImage = evidence.getFreshImage();
        byte[] bArr4 = (freshImage == null || this.visionModel == null || evidence.getProtected()) ? null : freshImage;
        if (bArr4 != null) {
            chatModel = this.visionModel;
            Intrinsics.checkNotNull(chatModel);
        } else {
            chatModel = this.textModel;
        }
        ChatModel chatModel3 = chatModel;
        c14342.L$0 = str;
        c14342.L$1 = criteria;
        c14342.L$2 = str2;
        c14342.L$3 = evidence;
        c14342.L$4 = list;
        c14342.L$5 = listForAnswer;
        c14342.L$6 = listSources;
        c14342.L$7 = bArr4;
        c14342.L$8 = chatModel3;
        c14342.label = 1;
        byte[] bArr5 = bArr4;
        list2 = listForAnswer;
        obj = coroutine_suspended;
        objAsk = ask(chatModel3, str, criteria, str2, evidence, listForAnswer, 6000, list, bArr5, c14342);
        if (objAsk == obj) {
            return obj;
        }
        list3 = list;
        str3 = str2;
        evidence2 = evidence;
        chatModel2 = chatModel3;
        bArr = bArr5;
        list4 = listSources;
        str4 = str;
        criteria2 = criteria;
        Asked asked2 = (Asked) objAsk;
        if (asked2 instanceof Asked.Done) {
            v = ((Asked.Done) asked2).getV();
            list6 = list4;
        } else {
            if (asked2 instanceof Asked.Failed) {
                return cannot(((Asked.Failed) asked2).getReason());
            }
            if (!Intrinsics.areEqual(asked2, Asked.TimedOut.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            Evidence evidenceTrimmed = trimmed(evidence2);
            c14342.L$0 = str4;
            c14342.L$1 = criteria2;
            c14342.L$2 = str3;
            c14342.L$3 = evidence2;
            c14342.L$4 = list3;
            c14342.L$5 = list4;
            c14342.L$6 = bArr;
            c14342.L$7 = null;
            c14342.L$8 = null;
            c14342.label = 2;
            List<String> list10 = list4;
            List<Observation> list11 = list2;
            byte[] bArr6 = bArr;
            List<String> list12 = list3;
            Evidence evidence5 = evidence2;
            String str8 = str3;
            objAsk = ask(chatModel2, str4, criteria2, str3, evidenceTrimmed, list11, 3000, list3, bArr6, c14342);
            if (objAsk == obj) {
                return obj;
            }
            criteria3 = criteria2;
            str5 = str4;
            list5 = list12;
            bArr2 = bArr6;
            list6 = list10;
            evidence3 = evidence5;
            str6 = str8;
            asked = (Asked) objAsk;
            if (asked instanceof Asked.Done) {
                if (asked instanceof Asked.Failed) {
                    return cannot(((Asked.Failed) asked).getReason());
                }
                if (Intrinsics.areEqual(asked, Asked.TimedOut.INSTANCE)) {
                    return cannot("核查超时");
                }
                throw new NoWhenBranchMatchedException();
            }
            v = ((Asked.Done) asked).getV();
            bArr = bArr2;
            evidence2 = evidence3;
            str3 = str6;
            criteria2 = criteria3;
            str4 = str5;
            list3 = list5;
        }
        i = WhenMappings.$EnumSwitchMapping$0[v.getVerdict().ordinal()];
        if (i != 1) {
            if (v.getChecks().size() < criteria2.getItems().size()) {
                return Verification.copy$default(v, Verdict.CannotVerify, null, NOT_EVERY_CRITERION, null, null, 26, null);
            }
            if (evidence2.getNothingRead()) {
                return v;
            }
            return INSTANCE.backstop$core(v, str4, str3, list6, bArr != null, evidence2.getToday());
        }
        if (i != 2) {
            if (i == 3) {
                return v;
            }
            throw new NoWhenBranchMatchedException();
        }
        if (!criteria2.getFallback()) {
        }
        if (StringsKt.isBlank(v.getReason())) {
            return Verification.copy$default(v, null, null, FAIL_WITHOUT_REASON, null, null, 27, null);
        }
        return v;
    }

    private final Verification cannot(String reason) {
        return new Verification(Verdict.CannotVerify, CollectionsKt.emptyList(), reason, null, null, 24, null);
    }

    /* JADX INFO: compiled from: Verifier.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\br\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/core/safety/verify/Verifier$Asked;", "", "Done", "Failed", "TimedOut", "Lcom/wangzan101/mika/core/safety/verify/Verifier$Asked$Done;", "Lcom/wangzan101/mika/core/safety/verify/Verifier$Asked$Failed;", "Lcom/wangzan101/mika/core/safety/verify/Verifier$Asked$TimedOut;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private interface Asked {

        /* JADX INFO: compiled from: Verifier.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/core/safety/verify/Verifier$Asked$Done;", "Lcom/wangzan101/mika/core/safety/verify/Verifier$Asked;", "v", "Lcom/wangzan101/mika/core/safety/verify/Verification;", "<init>", "(Lcom/wangzan101/mika/core/safety/verify/Verification;)V", "getV", "()Lcom/wangzan101/mika/core/safety/verify/Verification;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Done implements Asked {
            private final Verification v;

            public Done(Verification v) {
                Intrinsics.checkNotNullParameter(v, "v");
                this.v = v;
            }

            public final Verification getV() {
                return this.v;
            }
        }

        /* JADX INFO: compiled from: Verifier.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/core/safety/verify/Verifier$Asked$Failed;", "Lcom/wangzan101/mika/core/safety/verify/Verifier$Asked;", HelperHandoff.KEY_REASON, "", "<init>", "(Ljava/lang/String;)V", "getReason", "()Ljava/lang/String;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Failed implements Asked {
            private final String reason;

            public Failed(String reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.reason = reason;
            }

            public final String getReason() {
                return this.reason;
            }
        }

        /* JADX INFO: compiled from: Verifier.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/core/safety/verify/Verifier$Asked$TimedOut;", "Lcom/wangzan101/mika/core/safety/verify/Verifier$Asked;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class TimedOut implements Asked {
            public static final TimedOut INSTANCE = new TimedOut();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof TimedOut)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -1529679738;
            }

            public String toString() {
                return "TimedOut";
            }

            private TimedOut() {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object ask(ChatModel chatModel, String str, Criteria criteria, String str2, Evidence evidence, List<Observation> list, int i, List<String> list2, byte[] bArr, Continuation<? super Asked> continuation) {
        AnonymousClass1 anonymousClass1;
        Ref.BooleanRef booleanRef;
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object objWithTimeoutOrNull = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass2.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objWithTimeoutOrNull);
                Companion companion = INSTANCE;
                String strRequest = request(str, criteria, str2, evidence, companion.excerpts$core(str, str2, list, i, evidence.getToday()), list2);
                Part[] partArr = new Part[2];
                partArr[0] = new Part.Text(strRequest);
                partArr[1] = bArr != null ? ModelImage.part$default(ModelImage.INSTANCE, bArr, this.ops, null, 4, null) : null;
                List listListOfNotNull = CollectionsKt.listOfNotNull((Object[]) partArr);
                Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
                long jTimeoutMs = companion.timeoutMs(strRequest.length(), bArr != null ? 1 : 0);
                AnonymousClass2 anonymousClass3 = new AnonymousClass2(chatModel, listListOfNotNull, booleanRef2, null);
                anonymousClass2.L$0 = booleanRef2;
                anonymousClass2.label = 1;
                objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(jTimeoutMs, anonymousClass3, anonymousClass2);
                if (objWithTimeoutOrNull == coroutine_suspended) {
                    return coroutine_suspended;
                }
                booleanRef = booleanRef2;
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                booleanRef = (Ref.BooleanRef) anonymousClass2.L$0;
                ResultKt.throwOnFailure(objWithTimeoutOrNull);
            }
            Verification verification = (Verification) objWithTimeoutOrNull;
            if (verification != null) {
                return new Asked.Done(verification);
            }
            return booleanRef.element ? new Asked.Failed("核查器的回复无法解析") : Asked.TimedOut.INSTANCE;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            String message = e2.getMessage();
            if (message == null) {
                message = Reflection.getOrCreateKotlinClass(e2.getClass()).getSimpleName();
            }
            return new Asked.Failed("核查器出错:" + message);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.safety.verify.Verifier$ask$2, reason: invalid class name */
    /* JADX INFO: compiled from: Verifier.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/safety/verify/Verification;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.safety.verify.Verifier$ask$2", f = "Verifier.kt", i = {}, l = {166}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Verification>, Object> {
        final /* synthetic */ ChatModel $model;
        final /* synthetic */ List<Part> $parts;
        final /* synthetic */ Ref.BooleanRef $unparsed;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(ChatModel chatModel, List<? extends Part> list, Ref.BooleanRef booleanRef, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$model = chatModel;
            this.$parts = list;
            this.$unparsed = booleanRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$model, this.$parts, this.$unparsed, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Verification> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = ModelJson.INSTANCE.completeParsed(this.$model, Verifier.INSTANCE.getPROMPT(), CollectionsKt.listOf(new Message(Role.User, this.$parts, Author.Mika, false, 8, null)), new AnonymousClass1(Verifier.INSTANCE), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.$unparsed.element = ((Verification) obj) == null;
            return obj;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.core.safety.verify.Verifier$ask$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: Verifier.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<String, Verification> {
            AnonymousClass1(Object obj) {
                super(1, obj, Companion.class, "parse", "parse$core(Ljava/lang/String;)Lcom/wangzan101/mika/core/safety/verify/Verification;", 0);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Verification invoke(String p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                return ((Companion) this.receiver).parse$core(p0);
            }
        }
    }

    private final Evidence trimmed(Evidence e) {
        List<Observation> listTrimmedFresh = trimmedFresh(e.getFresh());
        byte[] freshImage = e.getFreshImage();
        EvidenceLedger ledger = e.getLedger();
        List listTakeLast = CollectionsKt.takeLast(e.getActions(), 10);
        boolean z = e.getProtected();
        boolean appOpened = e.getAppOpened();
        List<String> takeovers = e.getTakeovers();
        List<String> userFacts = e.getUserFacts();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(userFacts, 10));
        Iterator<T> it = userFacts.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt.take((String) it.next(), 3000));
        }
        return new Evidence(listTrimmedFresh, freshImage, ledger, listTakeLast, z, appOpened, takeovers, arrayList, e.getNowMs(), e.getZone());
    }

    private final List<Observation> trimmedFresh(List<Observation> fresh) {
        Observation observationCopy;
        ArrayList arrayList = new ArrayList();
        int length = 6000;
        for (Observation observation : fresh) {
            if (length <= 0) {
                observationCopy = null;
            } else {
                observationCopy = observation.copy((4091 & 1) != 0 ? observation.kind : null, (4091 & 2) != 0 ? observation.text : StringsKt.take(observation.getText(), length), (4091 & 4) != 0 ? observation.source : null, (4091 & 8) != 0 ? observation.place : null, (4091 & 16) != 0 ? observation.title : null, (4091 & 32) != 0 ? observation.media : null, (4091 & 64) != 0 ? observation.trust : null, (4091 & 128) != 0 ? observation.authored : null, (4091 & 256) != 0 ? observation.inputs : null, (4091 & 512) != 0 ? observation.step : 0, (4091 & 1024) != 0 ? observation.atMs : 0L, (4091 & 2048) != 0 ? observation.id : 0);
                length -= observationCopy.getText().length() + 1;
            }
            if (observationCopy != null) {
                arrayList.add(observationCopy);
            }
        }
        return arrayList;
    }

    /* JADX INFO: compiled from: Verifier.kt */
    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\"\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\nJE\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"2\u0006\u0010$\u001a\u00020\u00102\u0006\u0010%\u001a\u00020\u00102\f\u0010&\u001a\b\u0012\u0004\u0012\u00020#0\"2\u0006\u0010'\u001a\u00020\n2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010)H\u0000¢\u0006\u0002\b*J \u0010+\u001a\u00020\u00102\u0006\u0010$\u001a\u00020\u00102\u0006\u0010%\u001a\u00020\u00102\u0006\u0010,\u001a\u00020-H\u0002JG\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020/2\u0006\u0010$\u001a\u00020\u00102\u0006\u0010%\u001a\u00020\u00102\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00100\"2\u0006\u00102\u001a\u0002032\n\b\u0002\u0010(\u001a\u0004\u0018\u00010)H\u0000¢\u0006\u0002\b4J\u0017\u00105\u001a\u0004\u0018\u00010/2\u0006\u00106\u001a\u00020\u0010H\u0000¢\u0006\u0002\b7R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0010X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0010X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0010X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0010X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0010X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0010X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00100\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u001c\u001a\u00020\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001d\u0010\u001e¨\u00068"}, d2 = {"Lcom/wangzan101/mika/core/safety/verify/Verifier$Companion;", "", "<init>", "()V", "TIMEOUT_MS", "", "MAX_TIMEOUT_MS", "PER_IMAGE_MS", "PER_KB_MS", "TRIM_FRESH_CHARS", "", "TRIM_CHARS", "TRIM_ACTIONS", "TRIM_EXCERPT_CHARS", "FRESH_CHARS", "IMAGE", "", "timeoutMs", "textChars", "images", "NOT_IN_READS", "NOT_EVERY_CRITERION", "FAIL_WITHOUT_REASON", "FOLLOW_UP_UNCLEAR", "NOTHING_READ", "TRUNCATED", "STATUSES", "", "PROMPT", "getPROMPT", "()Ljava/lang/String;", "PROMPT$delegate", "Lkotlin/Lazy;", "excerpts", "", "Lcom/wangzan101/mika/core/screen/observation/Observation;", TaskService.EXTRA_GOAL, TaskService.EXTRA_ANSWER, "chosen", "budget", "today", "Ljava/time/LocalDate;", "excerpts$core", "freshShown", "e", "Lcom/wangzan101/mika/core/safety/verify/Evidence;", "backstop", "Lcom/wangzan101/mika/core/safety/verify/Verification;", "v", "screens", "imageSent", "", "backstop$core", "parse", "text", "parse$core", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final long timeoutMs(int textChars, int images) {
            return Math.min(Verifier.MAX_TIMEOUT_MS, (((long) images) * 20000) + 60000 + (((long) (textChars / 1024)) * 1000));
        }

        public final String getPROMPT() {
            return (String) Verifier.PROMPT$delegate.getValue();
        }

        public static /* synthetic */ List excerpts$core$default(Companion companion, String str, String str2, List list, int i, LocalDate localDate, int i2, Object obj) {
            if ((i2 & 16) != 0) {
                localDate = null;
            }
            return companion.excerpts$core(str, str2, list, i, localDate);
        }

        public final List<Observation> excerpts$core(String goal, String answer, List<Observation> chosen, int budget, LocalDate today) {
            Intrinsics.checkNotNullParameter(goal, "goal");
            Intrinsics.checkNotNullParameter(answer, "answer");
            Intrinsics.checkNotNullParameter(chosen, "chosen");
            List<Observation> list = chosen;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Grounding.INSTANCE.hitLines(goal, answer, ((Observation) it.next()).getText(), today));
            }
            ArrayList arrayList2 = arrayList;
            int i = 2;
            while (true) {
                int i2 = 0;
                if (-1 >= i) {
                    int iMax = Math.max(300, budget / RangesKt.coerceAtLeast(chosen.size(), 1));
                    ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                    for (Object obj : list) {
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        Observation observation = (Observation) obj;
                        arrayList3.add(observation.copy((4091 & 1) != 0 ? observation.kind : null, (4091 & 2) != 0 ? observation.text : EvidenceLedger.Companion.excerpt$default(EvidenceLedger.INSTANCE, observation.getText(), (Set) arrayList2.get(i2), 0, iMax, false, 16, null), (4091 & 4) != 0 ? observation.source : null, (4091 & 8) != 0 ? observation.place : null, (4091 & 16) != 0 ? observation.title : null, (4091 & 32) != 0 ? observation.media : null, (4091 & 64) != 0 ? observation.trust : null, (4091 & 128) != 0 ? observation.authored : null, (4091 & 256) != 0 ? observation.inputs : null, (4091 & 512) != 0 ? observation.step : 0, (4091 & 1024) != 0 ? observation.atMs : 0L, (4091 & 2048) != 0 ? observation.id : 0));
                        i2 = i3;
                    }
                    return arrayList3;
                }
                ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                int i4 = 0;
                for (Object obj2 : list) {
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    arrayList4.add(EvidenceLedger.Companion.excerpt$default(EvidenceLedger.INSTANCE, ((Observation) obj2).getText(), (Set) arrayList2.get(i4), i, 0, false, 24, null));
                    i4 = i5;
                }
                ArrayList arrayList5 = arrayList4;
                Iterator it2 = arrayList5.iterator();
                int length = 0;
                while (it2.hasNext()) {
                    length += ((String) it2.next()).length();
                }
                if (length <= budget) {
                    ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                    for (Object obj3 : list) {
                        int i6 = i2 + 1;
                        if (i2 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        Observation observation2 = (Observation) obj3;
                        arrayList6.add(observation2.copy((4091 & 1) != 0 ? observation2.kind : null, (4091 & 2) != 0 ? observation2.text : (String) arrayList5.get(i2), (4091 & 4) != 0 ? observation2.source : null, (4091 & 8) != 0 ? observation2.place : null, (4091 & 16) != 0 ? observation2.title : null, (4091 & 32) != 0 ? observation2.media : null, (4091 & 64) != 0 ? observation2.trust : null, (4091 & 128) != 0 ? observation2.authored : null, (4091 & 256) != 0 ? observation2.inputs : null, (4091 & 512) != 0 ? observation2.step : 0, (4091 & 1024) != 0 ? observation2.atMs : 0L, (4091 & 2048) != 0 ? observation2.id : 0));
                        i2 = i6;
                    }
                    return arrayList6;
                }
                i--;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String freshShown(String goal, String answer, Evidence e) {
            String freshText = e.getFreshText();
            return freshText.length() <= 4000 ? freshText : EvidenceLedger.INSTANCE.excerpt(freshText, Grounding.INSTANCE.hitLines(goal, answer, freshText, e.getToday()), 1, 4000, true);
        }

        public static /* synthetic */ Verification backstop$core$default(Companion companion, Verification verification, String str, String str2, List list, boolean z, LocalDate localDate, int i, Object obj) {
            if ((i & 32) != 0) {
                localDate = null;
            }
            return companion.backstop$core(verification, str, str2, list, z, localDate);
        }

        /* JADX WARN: Code duplicated, block: B:44:0x00e8  */
        /* JADX WARN: Code duplicated, block: B:49:0x00fc  */
        /* JADX WARN: Code duplicated, block: B:52:0x0106  */
        /* JADX WARN: Code duplicated, block: B:74:0x0115 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:75:0x0122 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:76:? A[LOOP:2: B:50:0x0100->B:76:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:7:0x003c A[EDGE_INSN: B:7:0x003c->B:23:0x0082 BREAK  A[LOOP:0: B:15:0x0058->B:69:0x0058]] */
        public final Verification backstop$core(Verification v, String goal, String answer, List<String> screens, boolean imageSent, LocalDate today) throws IOException {
            Verification verificationCopy$default;
            List<Grounding.Claim> unmatched;
            Iterator<T> it;
            Intrinsics.checkNotNullParameter(v, "v");
            Intrinsics.checkNotNullParameter(goal, "goal");
            Intrinsics.checkNotNullParameter(answer, "answer");
            Intrinsics.checkNotNullParameter(screens, "screens");
            Grounding.Result resultCheck = Grounding.INSTANCE.check(goal, answer, screens, today);
            Boolean found = resultCheck.getFound();
            boolean z = true;
            if (!Intrinsics.areEqual((Object) found, (Object) true)) {
                if (Intrinsics.areEqual((Object) found, (Object) false)) {
                    z = false;
                    break;
                }
                if (found != null) {
                    throw new NoWhenBranchMatchedException();
                }
                List<CriterionCheck> checks = v.getChecks();
                if (!(checks instanceof Collection) || !checks.isEmpty()) {
                    Iterator<T> it2 = checks.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            z = false;
                            break;
                        }
                        CriterionCheck criterionCheck = (CriterionCheck) it2.next();
                        if (Intrinsics.areEqual(criterionCheck.getStatus(), "met") && criterionCheck.getQuote() != null && Grounding.INSTANCE.quoteInReads(criterionCheck.getQuote(), screens)) {
                            break;
                        }
                    }
                } else {
                    z = false;
                    break;
                }
            }
            List<Grounding.Claim> unmatched2 = resultCheck.getUnmatched();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(unmatched2, 10));
            Iterator<T> it3 = unmatched2.iterator();
            while (it3.hasNext()) {
                arrayList.add(((Grounding.Claim) it3.next()).getText());
            }
            ArrayList arrayList2 = arrayList;
            if (z) {
                verificationCopy$default = v;
            } else if (imageSent) {
                List<Grounding.Claim> unmatched3 = resultCheck.getUnmatched();
                if ((unmatched3 instanceof Collection) && unmatched3.isEmpty()) {
                    if (!resultCheck.getAnchored()) {
                        unmatched = resultCheck.getUnmatched();
                        if (unmatched instanceof Collection) {
                            it = unmatched.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (((Grounding.Claim) it.next()).getKind() == Grounding.Kind.Quote) {
                                        verificationCopy$default = Verification.copy$default(v, Verdict.CannotVerify, null, Verifier.NOT_IN_READS, null, arrayList2, 10, null);
                                    }
                                }
                            }
                        } else {
                            it = unmatched.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (((Grounding.Claim) it.next()).getKind() == Grounding.Kind.Quote) {
                                        verificationCopy$default = Verification.copy$default(v, Verdict.CannotVerify, null, Verifier.NOT_IN_READS, null, arrayList2, 10, null);
                                    }
                                }
                            }
                        }
                    }
                    verificationCopy$default = Verification.copy$default(v, null, null, null, "image", arrayList2, 7, null);
                } else {
                    Iterator<T> it4 = unmatched3.iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            if (!((Grounding.Claim) it4.next()).getVisualOnly()) {
                            }
                        } else {
                            if (!resultCheck.getAnchored()) {
                                unmatched = resultCheck.getUnmatched();
                                if ((unmatched instanceof Collection) || !unmatched.isEmpty()) {
                                    it = unmatched.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            if (((Grounding.Claim) it.next()).getKind() == Grounding.Kind.Quote) {
                                            }
                                        }
                                    }
                                }
                            }
                            verificationCopy$default = Verification.copy$default(v, null, null, null, "image", arrayList2, 7, null);
                        }
                        verificationCopy$default = Verification.copy$default(v, Verdict.CannotVerify, null, Verifier.NOT_IN_READS, null, arrayList2, 10, null);
                    }
                }
            } else {
                verificationCopy$default = Verification.copy$default(v, Verdict.CannotVerify, null, Verifier.NOT_IN_READS, null, arrayList2, 10, null);
            }
            if (verificationCopy$default.getVerdict() != Verdict.Pass || !Grounding.INSTANCE.builtOnTruncated(answer, screens)) {
                return verificationCopy$default;
            }
            return Verification.copy$default(verificationCopy$default, Verdict.CannotVerify, null, Verifier.TRUNCATED, null, null, 26, null);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:20:0x006e  */
        /* JADX WARN: Code restructure failed: missing block: B:100:0x01ad, code lost:
        
            r11 = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:101:0x01ae, code lost:
        
            if (r11 == null) goto L112;
         */
        /* JADX WARN: Code restructure failed: missing block: B:103:0x01b4, code lost:
        
            if (r11.getIsString() == false) goto L105;
         */
        /* JADX WARN: Code restructure failed: missing block: B:105:0x01b7, code lost:
        
            r11 = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:106:0x01b8, code lost:
        
            if (r11 == null) goto L112;
         */
        /* JADX WARN: Code restructure failed: missing block: B:107:0x01ba, code lost:
        
            r11 = r11.getContent();
         */
        /* JADX WARN: Code restructure failed: missing block: B:108:0x01be, code lost:
        
            if (r11 == null) goto L112;
         */
        /* JADX WARN: Code restructure failed: missing block: B:110:0x01c7, code lost:
        
            if (kotlin.text.StringsKt.isBlank(r11) != false) goto L112;
         */
        /* JADX WARN: Code restructure failed: missing block: B:112:0x01ca, code lost:
        
            r11 = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:113:0x01cb, code lost:
        
            r14 = new com.wangzan101.mika.core.safety.verify.CriterionCheck(r12, r13, r11);
         */
        /* JADX WARN: Code restructure failed: missing block: B:114:0x01d0, code lost:
        
            if (r14 == null) goto L157;
         */
        /* JADX WARN: Code restructure failed: missing block: B:115:0x01d2, code lost:
        
            r10.add(r14);
         */
        /* JADX WARN: Code restructure failed: missing block: B:116:0x01d7, code lost:
        
            r17 = r10;
            r0 = com.wangzan101.mika.core.model.ModelJson.INSTANCE.field(r0, com.wangzan101.mika.core.device.shell.HelperHandoff.KEY_REASON, "explanation");
         */
        /* JADX WARN: Code restructure failed: missing block: B:117:0x01ed, code lost:
        
            if ((r0 instanceof kotlinx.serialization.json.JsonPrimitive) == false) goto L119;
         */
        /* JADX WARN: Code restructure failed: missing block: B:118:0x01ef, code lost:
        
            r0 = (kotlinx.serialization.json.JsonPrimitive) r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:119:0x01f2, code lost:
        
            r0 = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:120:0x01f3, code lost:
        
            if (r0 == null) goto L124;
         */
        /* JADX WARN: Code restructure failed: missing block: B:121:0x01f5, code lost:
        
            r0 = kotlinx.serialization.json.JsonElementKt.getContentOrNull(r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:122:0x01f9, code lost:
        
            if (r0 == null) goto L124;
         */
        /* JADX WARN: Code restructure failed: missing block: B:123:0x01fb, code lost:
        
            r1 = kotlin.text.StringsKt.trim((java.lang.CharSequence) r0).toString();
         */
        /* JADX WARN: Code restructure failed: missing block: B:124:0x0205, code lost:
        
            if (r1 != null) goto L126;
         */
        /* JADX WARN: Code restructure failed: missing block: B:125:0x0207, code lost:
        
            r18 = "";
         */
        /* JADX WARN: Code restructure failed: missing block: B:126:0x020c, code lost:
        
            r18 = r1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:127:0x020e, code lost:
        
            r0 = r17;
            r1 = r0 instanceof java.util.Collection;
         */
        /* JADX WARN: Code restructure failed: missing block: B:128:0x0214, code lost:
        
            if (r1 == false) goto L132;
         */
        /* JADX WARN: Code restructure failed: missing block: B:130:0x021d, code lost:
        
            if (r0.isEmpty() == false) goto L132;
         */
        /* JADX WARN: Code restructure failed: missing block: B:132:0x0220, code lost:
        
            r3 = r0.iterator();
         */
        /* JADX WARN: Code restructure failed: missing block: B:134:0x0228, code lost:
        
            if (r3.hasNext() == false) goto L162;
         */
        /* JADX WARN: Code restructure failed: missing block: B:136:0x023a, code lost:
        
            if (kotlin.jvm.internal.Intrinsics.areEqual(((com.wangzan101.mika.core.safety.verify.CriterionCheck) r3.next()).getStatus(), "unmet") == false) goto L164;
         */
        /* JADX WARN: Code restructure failed: missing block: B:137:0x023c, code lost:
        
            r2 = com.wangzan101.mika.core.safety.verify.Verdict.Fail;
         */
        /* JADX WARN: Code restructure failed: missing block: B:140:0x0243, code lost:
        
            if (r2 != com.wangzan101.mika.core.safety.verify.Verdict.Pass) goto L138;
         */
        /* JADX WARN: Code restructure failed: missing block: B:141:0x0245, code lost:
        
            if (r1 == false) goto L145;
         */
        /* JADX WARN: Code restructure failed: missing block: B:143:0x024e, code lost:
        
            if (r0.isEmpty() == false) goto L145;
         */
        /* JADX WARN: Code restructure failed: missing block: B:145:0x0251, code lost:
        
            r0 = r0.iterator();
         */
        /* JADX WARN: Code restructure failed: missing block: B:147:0x0259, code lost:
        
            if (r0.hasNext() == false) goto L159;
         */
        /* JADX WARN: Code restructure failed: missing block: B:149:0x0269, code lost:
        
            if (kotlin.jvm.internal.Intrinsics.areEqual(((com.wangzan101.mika.core.safety.verify.CriterionCheck) r0.next()).getStatus(), androidx.core.os.EnvironmentCompat.MEDIA_UNKNOWN) == false) goto L161;
         */
        /* JADX WARN: Code restructure failed: missing block: B:150:0x026b, code lost:
        
            r2 = com.wangzan101.mika.core.safety.verify.Verdict.CannotVerify;
         */
        /* JADX WARN: Code restructure failed: missing block: B:152:0x027c, code lost:
        
            return new com.wangzan101.mika.core.safety.verify.Verification(r2, r17, r18, null, null, 24, null);
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0082, code lost:
        
            if (r2.equals("pass") == false) goto L153;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x008c, code lost:
        
            if (r2.equals("fail") == false) goto L153;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0094, code lost:
        
            if (r2.equals(androidx.core.os.EnvironmentCompat.MEDIA_UNKNOWN) == false) goto L153;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x009e, code lost:
        
            if (r2.equals("cannot_verify") == false) goto L153;
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x00a8, code lost:
        
            if (r2.equals("cannotverify") == false) goto L153;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x00ac, code lost:
        
            r2 = com.wangzan101.mika.core.safety.verify.Verdict.CannotVerify;
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x00b5, code lost:
        
            if (r2.equals("passed") == false) goto L153;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x00b9, code lost:
        
            r2 = com.wangzan101.mika.core.safety.verify.Verdict.Pass;
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x00c2, code lost:
        
            if (r2.equals("failed") == false) goto L153;
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x00c6, code lost:
        
            r2 = com.wangzan101.mika.core.safety.verify.Verdict.Fail;
         */
        /* JADX WARN: Code restructure failed: missing block: B:49:0x00c8, code lost:
        
            r5 = com.wangzan101.mika.core.model.ModelJson.INSTANCE.field(r0, "checks", "criteria_checks", "results");
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:0x00de, code lost:
        
            if ((r5 instanceof kotlinx.serialization.json.JsonArray) == false) goto L52;
         */
        /* JADX WARN: Code restructure failed: missing block: B:51:0x00e0, code lost:
        
            r5 = (kotlinx.serialization.json.JsonArray) r5;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x00e3, code lost:
        
            r5 = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:53:0x00e4, code lost:
        
            r5 = r5;
         */
        /* JADX WARN: Code restructure failed: missing block: B:54:0x00e6, code lost:
        
            if (r5 != null) goto L56;
         */
        /* JADX WARN: Code restructure failed: missing block: B:55:0x00e8, code lost:
        
            r5 = kotlin.collections.CollectionsKt.emptyList();
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x00ec, code lost:
        
            r10 = new java.util.ArrayList();
            r5 = r5.iterator();
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x00fd, code lost:
        
            if (r5.hasNext() == false) goto L154;
         */
        /* JADX WARN: Code restructure failed: missing block: B:59:0x00ff, code lost:
        
            r11 = (kotlinx.serialization.json.JsonElement) r5.next();
         */
        /* JADX WARN: Code restructure failed: missing block: B:60:0x0107, code lost:
        
            if ((r11 instanceof kotlinx.serialization.json.JsonObject) == false) goto L62;
         */
        /* JADX WARN: Code restructure failed: missing block: B:61:0x0109, code lost:
        
            r11 = (kotlinx.serialization.json.JsonObject) r11;
         */
        /* JADX WARN: Code restructure failed: missing block: B:62:0x010c, code lost:
        
            r11 = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:63:0x010d, code lost:
        
            if (r11 != null) goto L65;
         */
        /* JADX WARN: Code restructure failed: missing block: B:64:0x010f, code lost:
        
            r14 = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:65:0x0112, code lost:
        
            r12 = com.wangzan101.mika.core.model.ModelJson.INSTANCE.field(r11, "criterion", "criteria", "item");
         */
        /* JADX WARN: Code restructure failed: missing block: B:66:0x0128, code lost:
        
            if ((r12 instanceof kotlinx.serialization.json.JsonPrimitive) == false) goto L68;
         */
        /* JADX WARN: Code restructure failed: missing block: B:67:0x012a, code lost:
        
            r12 = (kotlinx.serialization.json.JsonPrimitive) r12;
         */
        /* JADX WARN: Code restructure failed: missing block: B:68:0x012d, code lost:
        
            r12 = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:69:0x012e, code lost:
        
            if (r12 == null) goto L64;
         */
        /* JADX WARN: Code restructure failed: missing block: B:70:0x0130, code lost:
        
            r12 = kotlinx.serialization.json.JsonElementKt.getContentOrNull(r12);
         */
        /* JADX WARN: Code restructure failed: missing block: B:71:0x0134, code lost:
        
            if (r12 == null) goto L64;
         */
        /* JADX WARN: Code restructure failed: missing block: B:72:0x0136, code lost:
        
            r12 = kotlin.text.StringsKt.trim((java.lang.CharSequence) r12).toString();
         */
        /* JADX WARN: Code restructure failed: missing block: B:73:0x0140, code lost:
        
            if (r12 == null) goto L64;
         */
        /* JADX WARN: Code restructure failed: missing block: B:75:0x0149, code lost:
        
            if (r12.length() <= 0) goto L77;
         */
        /* JADX WARN: Code restructure failed: missing block: B:77:0x014c, code lost:
        
            r12 = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:78:0x014d, code lost:
        
            if (r12 != null) goto L80;
         */
        /* JADX WARN: Code restructure failed: missing block: B:80:0x0150, code lost:
        
            r13 = com.wangzan101.mika.core.model.ModelJson.INSTANCE.field(r11, androidx.core.app.NotificationCompat.CATEGORY_STATUS, "state");
         */
        /* JADX WARN: Code restructure failed: missing block: B:81:0x0162, code lost:
        
            if ((r13 instanceof kotlinx.serialization.json.JsonPrimitive) == false) goto L83;
         */
        /* JADX WARN: Code restructure failed: missing block: B:82:0x0164, code lost:
        
            r13 = (kotlinx.serialization.json.JsonPrimitive) r13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:83:0x0167, code lost:
        
            r13 = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:84:0x0168, code lost:
        
            if (r13 == null) goto L96;
         */
        /* JADX WARN: Code restructure failed: missing block: B:85:0x016a, code lost:
        
            r13 = kotlinx.serialization.json.JsonElementKt.getContentOrNull(r13);
         */
        /* JADX WARN: Code restructure failed: missing block: B:86:0x016e, code lost:
        
            if (r13 == null) goto L96;
         */
        /* JADX WARN: Code restructure failed: missing block: B:87:0x0170, code lost:
        
            r13 = kotlin.text.StringsKt.trim((java.lang.CharSequence) r13).toString();
         */
        /* JADX WARN: Code restructure failed: missing block: B:88:0x017a, code lost:
        
            if (r13 == null) goto L96;
         */
        /* JADX WARN: Code restructure failed: missing block: B:89:0x017c, code lost:
        
            r13 = r13.toLowerCase(java.util.Locale.ROOT);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r13, "toLowerCase(...)");
         */
        /* JADX WARN: Code restructure failed: missing block: B:90:0x0185, code lost:
        
            if (r13 == null) goto L96;
         */
        /* JADX WARN: Code restructure failed: missing block: B:92:0x018f, code lost:
        
            if (com.wangzan101.mika.core.safety.verify.Verifier.STATUSES.contains(r13) == false) goto L94;
         */
        /* JADX WARN: Code restructure failed: missing block: B:94:0x0192, code lost:
        
            r13 = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:95:0x0193, code lost:
        
            if (r13 != null) goto L97;
         */
        /* JADX WARN: Code restructure failed: missing block: B:96:0x0195, code lost:
        
            r13 = androidx.core.os.EnvironmentCompat.MEDIA_UNKNOWN;
         */
        /* JADX WARN: Code restructure failed: missing block: B:97:0x0196, code lost:
        
            r11 = com.wangzan101.mika.core.model.ModelJson.INSTANCE.field(r11, "quote", "evidence");
         */
        /* JADX WARN: Code restructure failed: missing block: B:98:0x01a8, code lost:
        
            if ((r11 instanceof kotlinx.serialization.json.JsonPrimitive) == false) goto L100;
         */
        /* JADX WARN: Code restructure failed: missing block: B:99:0x01aa, code lost:
        
            r11 = (kotlinx.serialization.json.JsonPrimitive) r11;
         */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final com.wangzan101.mika.core.safety.verify.Verification parse$core(java.lang.String r24) throws java.io.IOException {
            /*
                Method dump skipped, instruction units count: 668
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.safety.verify.Verifier.Companion.parse$core(java.lang.String):com.wangzan101.mika.core.safety.verify.Verification");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String PROMPT_delegate$lambda$17() {
        return Prompts.INSTANCE.role("verifier");
    }

    private final String request(String goal, Criteria c, String answer, Evidence e, List<Observation> shown, List<String> earlierGoals) {
        String str;
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, TaskService.EXTRA_GOAL, goal);
        if (!earlierGoals.isEmpty()) {
            List<String> list = earlierGoals;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(JsonElementKt.JsonPrimitive((String) it.next()));
            }
            jsonObjectBuilder.put("earlierGoals", new JsonArray(arrayList));
        }
        List<String> items = c.getItems();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
        Iterator<T> it2 = items.iterator();
        while (it2.hasNext()) {
            arrayList2.add(JsonElementKt.JsonPrimitive((String) it2.next()));
        }
        jsonObjectBuilder.put("criteria", new JsonArray(arrayList2));
        if (c.getFallback()) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "criteriaNote", "没有另列标准,criteria 只是用户原话本身,请对照用户的目标核对");
        }
        JsonElementBuildersKt.put(jsonObjectBuilder, "kind", c.getKind());
        JsonElementBuildersKt.put(jsonObjectBuilder, TaskService.EXTRA_ANSWER, answer);
        if (e.getNothingRead()) {
            str = NOTHING_READ;
        } else {
            String strFreshShown = INSTANCE.freshShown(goal, answer, e);
            if (StringsKt.isBlank(strFreshShown)) {
                strFreshShown = e.getProtected() ? "(页面受防截屏保护,读不到)" : "(没读到文字)";
            }
            str = strFreshShown;
        }
        JsonElementBuildersKt.put(jsonObjectBuilder, "freshLook", str);
        List<Observation> list2 = shown;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (Observation observation : list2) {
            JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
            if (observation.getStep() > 0) {
                JsonElementBuildersKt.put(jsonObjectBuilder2, "step", Integer.valueOf(observation.getStep()));
            }
            JsonElementBuildersKt.put(jsonObjectBuilder2, "kind", observation.getKind().getWire());
            String source = observation.getSource();
            if (source != null) {
                JsonElementBuildersKt.put(jsonObjectBuilder2, TaskService.EXTRA_SOURCE, source);
            }
            String where = observation.getWhere();
            if (where != null) {
                JsonElementBuildersKt.put(jsonObjectBuilder2, "where", where);
            }
            String title = observation.getTitle();
            if (title != null) {
                JsonElementBuildersKt.put(jsonObjectBuilder2, TerminalActivity.EXTRA_TITLE, title);
            }
            JsonElementBuildersKt.put(jsonObjectBuilder2, "text", observation.getText());
            arrayList3.add(jsonObjectBuilder2.build());
        }
        jsonObjectBuilder.put("ledger", new JsonArray(arrayList3));
        List<String> actions = e.getActions();
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(actions, 10));
        Iterator<T> it3 = actions.iterator();
        while (it3.hasNext()) {
            arrayList4.add(JsonElementKt.JsonPrimitive((String) it3.next()));
        }
        jsonObjectBuilder.put("actions", new JsonArray(arrayList4));
        if (!e.getTakeovers().isEmpty()) {
            List<String> takeovers = e.getTakeovers();
            ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(takeovers, 10));
            Iterator<T> it4 = takeovers.iterator();
            while (it4.hasNext()) {
                arrayList5.add(JsonElementKt.JsonPrimitive((String) it4.next()));
            }
            jsonObjectBuilder.put("takeovers", new JsonArray(arrayList5));
        }
        if (!e.getUserFacts().isEmpty()) {
            List<String> userFacts = e.getUserFacts();
            ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(userFacts, 10));
            Iterator<T> it5 = userFacts.iterator();
            while (it5.hasNext()) {
                arrayList6.add(JsonElementKt.JsonPrimitive((String) it5.next()));
            }
            jsonObjectBuilder.put("userFacts", new JsonArray(arrayList6));
        }
        return "下面是待核对的材料(JSON,字段说明见系统提示):\n" + jsonObjectBuilder.build();
    }
}
