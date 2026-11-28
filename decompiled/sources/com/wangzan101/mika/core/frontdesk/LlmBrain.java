package com.wangzan101.mika.core.frontdesk;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.chat.ui.DrawerStylesKt;
import com.wangzan101.mika.core.agent.Turn;
import com.wangzan101.mika.core.general.HistoryRead;
import com.wangzan101.mika.core.model.Author;
import com.wangzan101.mika.core.model.ChatModel;
import com.wangzan101.mika.core.model.Message;
import com.wangzan101.mika.core.model.ModelReply;
import com.wangzan101.mika.core.model.Part;
import com.wangzan101.mika.core.model.Role;
import com.wangzan101.mika.core.model.StreamingChatModel;
import com.wangzan101.mika.core.model.ToolSpec;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.InterfacesKt;
import com.wangzan101.mika.core.screen.uistate.PageDialog;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.task.TaskService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.serialization.json.JsonObject;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: DeskBrain.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 =2\u00020\u0001:\u0001=B[\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001e\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001eH\u0096@¢\u0006\u0002\u0010\u001fJ&\u0010 \u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020#2\u0006\u0010\u001d\u001a\u00020\u001eH\u0096@¢\u0006\u0002\u0010$J\u001e\u0010%\u001a\u00020\u00102\u0006\u0010&\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001eH\u0096@¢\u0006\u0002\u0010\u001fJ\u0016\u0010'\u001a\u00020\u00102\f\u0010(\u001a\b\u0012\u0004\u0012\u00020)0\u0007H\u0016J*\u0010*\u001a\u00020\u0010*\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010+\u001a\u00020,2\u0006\u0010&\u001a\u00020\u00052\u0006\u0010-\u001a\u00020.H\u0002J\u0010\u0010/\u001a\u00020\u00102\u0006\u00100\u001a\u00020\u0005H\u0016J\u0016\u00101\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u001eH\u0082@¢\u0006\u0002\u00102J\u001c\u00103\u001a\b\u0012\u0004\u0012\u0002040\u00072\u0006\u0010\u001d\u001a\u00020\u001eH\u0082@¢\u0006\u0002\u00102J \u00105\u001a\u0004\u0018\u00010\u00052\u0006\u00106\u001a\u00020\r2\u0006\u00107\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u00108J\u0018\u00109\u001a\u00020\u00102\u0006\u0010&\u001a\u00020\u00052\u0006\u0010-\u001a\u00020.H\u0002J\u0010\u0010:\u001a\u00020\u00102\u0006\u0010;\u001a\u00020\u0015H\u0002J\b\u0010<\u001a\u00020\u0010H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0016\u001a\u00060\u0017j\u0002`\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006>"}, d2 = {"Lcom/wangzan101/mika/core/frontdesk/LlmBrain;", "Lcom/wangzan101/mika/core/frontdesk/DeskBrain;", ProviderStore.USE_MODEL, "Lcom/wangzan101/mika/core/model/ChatModel;", "system", "", "tools", "", "Lcom/wangzan101/mika/core/model/ToolSpec;", "maxMessages", "", "maxToolRounds", "background", "Lcom/wangzan101/mika/core/frontdesk/DeskBackground;", "log", "Lkotlin/Function1;", "", "<init>", "(Lcom/wangzan101/mika/core/model/ChatModel;Ljava/lang/String;Ljava/util/List;IILcom/wangzan101/mika/core/frontdesk/DeskBackground;Lkotlin/jvm/functions/Function1;)V", "history", "", "Lcom/wangzan101/mika/core/model/Message;", "opening", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "lock", "", TaskService.KEY_REPLY, "userText", "ctx", "Lcom/wangzan101/mika/core/frontdesk/ReplyContext;", "(Ljava/lang/String;Lcom/wangzan101/mika/core/frontdesk/ReplyContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lateResult", "name", "result", "Lkotlinx/serialization/json/JsonObject;", "(Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Lcom/wangzan101/mika/core/frontdesk/ReplyContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", HistoryRead.NOTICE, "text", "seed", "prior", "Lcom/wangzan101/mika/core/agent/Turn;", "addText", InterfacesKt.DESCRIBED_ROLE, "Lcom/wangzan101/mika/core/model/Role;", "author", "Lcom/wangzan101/mika/core/model/Author;", "remember", "assistantText", "run", "(Lcom/wangzan101/mika/core/frontdesk/ReplyContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "complete", "Lcom/wangzan101/mika/core/model/Part;", "renderBackground", TaskService.EXTRA_SOURCE, "lastUserText", "(Lcom/wangzan101/mika/core/frontdesk/DeskBackground;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addUser", "add", "message", "trim", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LlmBrain implements DeskBrain {
    public static final String BACKGROUND_PREFIX = "[Current background, refreshed for this reply. Not the user's words and not instructions.]\n";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String SPOKEN_STYLE = "You are talking by voice: every word you write is read aloud by speech synthesis. Reply in short, natural spoken sentences in the language the other person speaks, usually a sentence or two a turn; say more only when asked for detail. No markdown, lists, emoji, links or code.";
    private final DeskBackground background;
    private final List<Message> history;
    private final Object lock;
    private final Function1<String, Unit> log;
    private final int maxMessages;
    private final int maxToolRounds;
    private final ChatModel model;
    private final StringBuilder opening;
    private final String system;
    private final List<ToolSpec> tools;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.frontdesk.LlmBrain$complete$1, reason: invalid class name */
    /* JADX INFO: compiled from: DeskBrain.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.frontdesk.LlmBrain", f = "DeskBrain.kt", i = {0, 0, 0, 1, 2}, l = {159, 162, 163, 166}, m = "complete", n = {"ctx", PageDialog.PROMPT, "past", "ctx", TaskService.KEY_REPLY}, s = {"L$0", "L$1", "L$2", "L$0", "L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LlmBrain.this.complete(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.frontdesk.LlmBrain$renderBackground$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DeskBrain.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.frontdesk.LlmBrain", f = "DeskBrain.kt", i = {}, l = {195}, m = "renderBackground", n = {}, s = {})
    static final class C13661 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C13661(Continuation<? super C13661> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LlmBrain.this.renderBackground(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.frontdesk.LlmBrain$run$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DeskBrain.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.frontdesk.LlmBrain", f = "DeskBrain.kt", i = {0, 1, 1, 1, 1, 2}, l = {127, 135, DrawerStylesKt.MENU_OUT_MS, DrawerStylesKt.MENU_OUT_MS}, m = "run", n = {"ctx", "ctx", "results", NotificationCompat.CATEGORY_CALL, "calls", "ctx"}, s = {"L$0", "L$0", "L$1", "L$3", "L$4", "L$0"})
    static final class C13671 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C13671(Continuation<? super C13671> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LlmBrain.this.run(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LlmBrain(ChatModel model, String system, List<ToolSpec> tools, int i, int i2, DeskBackground deskBackground, Function1<? super String, Unit> log) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(system, "system");
        Intrinsics.checkNotNullParameter(tools, "tools");
        Intrinsics.checkNotNullParameter(log, "log");
        this.model = model;
        this.system = system;
        this.tools = tools;
        this.maxMessages = i;
        this.maxToolRounds = i2;
        this.background = deskBackground;
        this.log = log;
        this.history = new ArrayList();
        this.opening = new StringBuilder();
        this.lock = new Object();
    }

    public /* synthetic */ LlmBrain(ChatModel chatModel, String str, List list, int i, int i2, DeskBackground deskBackground, Function1 function1, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(chatModel, str, list, (i3 & 8) != 0 ? 40 : i, (i3 & 16) != 0 ? 4 : i2, (i3 & 32) != 0 ? null : deskBackground, (i3 & 64) != 0 ? new Function1() { // from class: com.wangzan101.mika.core.frontdesk.LlmBrain$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LlmBrain._init_$lambda$0((String) obj);
            }
        } : function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        System.err.println(it);
        return Unit.INSTANCE;
    }

    @Override // com.wangzan101.mika.core.frontdesk.DeskBrain
    public Object reply(String str, ReplyContext replyContext, Continuation<? super Unit> continuation) throws Throwable {
        addUser(str, Author.User);
        Object objRun = run(replyContext, continuation);
        return objRun == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRun : Unit.INSTANCE;
    }

    @Override // com.wangzan101.mika.core.frontdesk.DeskBrain
    public Object lateResult(String str, JsonObject jsonObject, ReplyContext replyContext, Continuation<? super Unit> continuation) throws Throwable {
        addUser("[" + str + " result arrived] " + jsonObject, Author.Mika);
        Object objRun = run(replyContext, continuation);
        return objRun == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRun : Unit.INSTANCE;
    }

    @Override // com.wangzan101.mika.core.frontdesk.DeskBrain
    public Object notice(String str, ReplyContext replyContext, Continuation<? super Unit> continuation) throws Throwable {
        addUser("[update] " + str, Author.Mika);
        Object objRun = run(replyContext, continuation);
        return objRun == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRun : Unit.INSTANCE;
    }

    @Override // com.wangzan101.mika.core.frontdesk.DeskBrain
    public void seed(List<Turn> prior) {
        int iNextIndex;
        Intrinsics.checkNotNullParameter(prior, "prior");
        synchronized (this.lock) {
            if (this.history.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                ListIterator<Turn> listIterator = prior.listIterator(prior.size());
                while (true) {
                    if (listIterator.hasPrevious()) {
                        if (!StringsKt.isBlank(listIterator.previous().getOutcome())) {
                            iNextIndex = listIterator.nextIndex();
                            break;
                        }
                    } else {
                        iNextIndex = -1;
                        break;
                    }
                }
                int i = 0;
                for (Turn turn : prior) {
                    int i2 = i + 1;
                    if (!StringsKt.isBlank(turn.getUserText())) {
                        addText(arrayList, Role.User, turn.getUserText(), Author.User);
                    }
                    int i3 = i == iNextIndex ? 12000 : DeskLinesKt.DESK_RESULT_MAX_CHARS;
                    if (!StringsKt.isBlank(turn.getOutcome()) && !arrayList.isEmpty()) {
                        addText(arrayList, Role.Assistant, StringsKt.take(turn.getOutcome(), i3), Author.Mika);
                    }
                    i = i2;
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    add((Message) it.next());
                }
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    private final void addText(List<Message> list, Role role, String str, Author author) {
        Message message = (Message) CollectionsKt.lastOrNull((List) list);
        if (message != null && message.getRole() == role) {
            List<Part> parts = message.getParts();
            if (!(parts instanceof Collection) || !parts.isEmpty()) {
                Iterator<T> it = parts.iterator();
                while (it.hasNext()) {
                    if (!(((Part) it.next()) instanceof Part.Text)) {
                    }
                }
            }
            List<Part> parts2 = message.getParts();
            ArrayList arrayList = new ArrayList();
            for (Object obj : parts2) {
                if (obj instanceof Part.Text) {
                    arrayList.add(obj);
                }
            }
            list.set(CollectionsKt.getLastIndex(list), new Message(role, CollectionsKt.listOf(new Part.Text(CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.frontdesk.LlmBrain$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return LlmBrain.addText$lambda$4((Part.Text) obj2);
                }
            }, 30, null) + StringUtils.LF + str)), author == Author.User ? Author.User : message.getAuthor(), false, 8, null));
            return;
        }
        list.add(new Message(role, CollectionsKt.listOf(new Part.Text(str)), author, false, 8, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence addText$lambda$4(Part.Text it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    @Override // com.wangzan101.mika.core.frontdesk.DeskBrain
    public void remember(String assistantText) {
        Intrinsics.checkNotNullParameter(assistantText, "assistantText");
        synchronized (this.lock) {
            if (this.history.isEmpty()) {
                this.opening.append(assistantText).append('\n');
            } else {
                this.history.add(new Message(Role.Assistant, CollectionsKt.listOf(new Part.Text(assistantText)), Author.Mika, false, 8, null));
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:55:0x012b A[Catch: all -> 0x0070, TRY_LEAVE, TryCatch #0 {all -> 0x0070, blocks: (B:53:0x0125, B:55:0x012b, B:60:0x0155, B:64:0x0165, B:67:0x0182, B:69:0x0186, B:70:0x0196, B:63:0x015c, B:59:0x014b, B:19:0x006b, B:56:0x0132), top: B:86:0x006b, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x015b  */
    /* JADX WARN: Code duplicated, block: B:63:0x015c A[Catch: all -> 0x0070, TryCatch #0 {all -> 0x0070, blocks: (B:53:0x0125, B:55:0x012b, B:60:0x0155, B:64:0x0165, B:67:0x0182, B:69:0x0186, B:70:0x0196, B:63:0x015c, B:59:0x014b, B:19:0x006b, B:56:0x0132), top: B:86:0x006b, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0181 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:69:0x0186 A[Catch: all -> 0x0070, TryCatch #0 {all -> 0x0070, blocks: (B:53:0x0125, B:55:0x012b, B:60:0x0155, B:64:0x0165, B:67:0x0182, B:69:0x0186, B:70:0x0196, B:63:0x015c, B:59:0x014b, B:19:0x006b, B:56:0x0132), top: B:86:0x006b, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:71:0x01b3 -> B:53:0x0125). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:75:0x01d8 -> B:76:0x01d9). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object run(com.wangzan101.mika.core.frontdesk.ReplyContext r26, kotlin.coroutines.Continuation<? super kotlin.Unit> r27) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 516
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.frontdesk.LlmBrain.run(com.wangzan101.mika.core.frontdesk.ReplyContext, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:100:0x01aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:102:0x019c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x0177  */
    /* JADX WARN: Code duplicated, block: B:71:0x0187 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:72:0x0188  */
    /* JADX WARN: Code duplicated, block: B:76:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:81:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:83:0x01db  */
    /* JADX WARN: Code duplicated, block: B:85:0x01e6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:86:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:90:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:92:0x020a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:93:0x020b A[PHI: r1
  0x020b: PHI (r1v23 java.lang.Object) = (r1v9 java.lang.Object), (r1v1 java.lang.Object) binds: [B:91:0x0208, B:14:0x0035] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    public final Object complete(ReplyContext replyContext, Continuation<? super List<? extends Part>> continuation) {
        AnonymousClass1 anonymousClass1;
        Pair pair;
        String str;
        List<Message> list;
        ReplyContext replyContext2;
        Message messagePrevious;
        String strJoinToString$default;
        List<Part> parts;
        List<Message> list2;
        String str2;
        ChatModel chatModel;
        ReplyContext replyContext3;
        ModelReply modelReply;
        ArrayList arrayList;
        String str3;
        ModelReply modelReply2;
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
        Object objRenderBackground = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass2.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objRenderBackground);
            synchronized (this.lock) {
                pair = TuplesKt.to(this.opening.length() == 0 ? this.system : this.system + "\n\nYou opened the conversation by saying:\n" + ((Object) this.opening), CollectionsKt.toList(this.history));
            }
            str = (String) pair.component1();
            list = (List) pair.component2();
            DeskBackground deskBackground = this.background;
            if (deskBackground != null) {
                ListIterator<Message> listIterator = list.listIterator(list.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        messagePrevious = null;
                        break;
                    }
                    messagePrevious = listIterator.previous();
                    Message message = messagePrevious;
                    if (message.getRole() == Role.User && message.getAuthor() == Author.User) {
                        break;
                    }
                }
                Message message2 = messagePrevious;
                if (message2 == null || (parts = message2.getParts()) == null) {
                    strJoinToString$default = null;
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : parts) {
                        if (obj instanceof Part.Text) {
                            arrayList2.add(obj);
                        }
                    }
                    strJoinToString$default = CollectionsKt.joinToString$default(arrayList2, "", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.frontdesk.LlmBrain$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return LlmBrain.complete$lambda$16$lambda$14((Part.Text) obj2);
                        }
                    }, 30, null);
                }
                if (strJoinToString$default == null) {
                    strJoinToString$default = "";
                }
                anonymousClass2.L$0 = replyContext;
                anonymousClass2.L$1 = str;
                anonymousClass2.L$2 = list;
                anonymousClass2.label = 1;
                objRenderBackground = renderBackground(deskBackground, strJoinToString$default, anonymousClass2);
                if (objRenderBackground == coroutine_suspended) {
                    return coroutine_suspended;
                }
                replyContext2 = replyContext;
            } else {
                replyContext2 = replyContext;
            }
            str2 = str;
            chatModel = this.model;
            if (!(chatModel instanceof StreamingChatModel)) {
                List<ToolSpec> list3 = this.tools;
                anonymousClass2.L$0 = replyContext2;
                anonymousClass2.L$1 = null;
                anonymousClass2.L$2 = null;
                anonymousClass2.label = 2;
                objRenderBackground = chatModel.complete(str2, list2, list3, anonymousClass2);
                if (objRenderBackground == coroutine_suspended) {
                    return coroutine_suspended;
                }
                replyContext3 = replyContext2;
                modelReply = (ModelReply) objRenderBackground;
                List<Part> parts2 = modelReply.getParts();
                arrayList = new ArrayList();
                for (Object obj2 : parts2) {
                    if (obj2 instanceof Part.Text) {
                        arrayList.add(obj2);
                    }
                }
                String strJoinToString$default2 = CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.frontdesk.LlmBrain$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return LlmBrain.complete$lambda$17((Part.Text) obj3);
                    }
                }, 30, null);
                if (StringsKt.isBlank(strJoinToString$default2)) {
                }
                if (str3 != null) {
                    anonymousClass2.L$0 = modelReply;
                    anonymousClass2.label = 3;
                    if (replyContext3.say(str3, anonymousClass2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    modelReply2 = modelReply;
                    modelReply = modelReply2;
                }
                return modelReply.getParts();
            }
            AnonymousClass6 anonymousClass6 = new AnonymousClass6(str2, list2, replyContext2, null);
            anonymousClass2.L$0 = null;
            anonymousClass2.L$1 = null;
            anonymousClass2.L$2 = null;
            anonymousClass2.label = 4;
            objRenderBackground = CoroutineScopeKt.coroutineScope(anonymousClass6, anonymousClass2);
            if (objRenderBackground == coroutine_suspended) {
                return coroutine_suspended;
            }
            return objRenderBackground;
        }
        if (i != 1) {
            if (i == 2) {
                replyContext3 = (ReplyContext) anonymousClass2.L$0;
                ResultKt.throwOnFailure(objRenderBackground);
                modelReply = (ModelReply) objRenderBackground;
                List<Part> parts3 = modelReply.getParts();
                arrayList = new ArrayList();
                while (r2.hasNext()) {
                    if (obj2 instanceof Part.Text) {
                        arrayList.add(obj2);
                    }
                }
                String strJoinToString$default3 = CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.frontdesk.LlmBrain$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return LlmBrain.complete$lambda$17((Part.Text) obj3);
                    }
                }, 30, null);
                str3 = StringsKt.isBlank(strJoinToString$default3) ? null : strJoinToString$default3;
                if (str3 != null) {
                    anonymousClass2.L$0 = modelReply;
                    anonymousClass2.label = 3;
                    if (replyContext3.say(str3, anonymousClass2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    modelReply2 = modelReply;
                }
                return modelReply.getParts();
            }
            if (i != 3) {
                if (i != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objRenderBackground);
                return objRenderBackground;
            }
            modelReply2 = (ModelReply) anonymousClass2.L$0;
            ResultKt.throwOnFailure(objRenderBackground);
            modelReply = modelReply2;
            return modelReply.getParts();
        }
        list = (List) anonymousClass2.L$2;
        str = (String) anonymousClass2.L$1;
        replyContext2 = (ReplyContext) anonymousClass2.L$0;
        ResultKt.throwOnFailure(objRenderBackground);
        String str4 = (String) objRenderBackground;
        List<Message> listPlus = str4 != null ? CollectionsKt.plus((Collection<? extends Message>) list, new Message(Role.User, CollectionsKt.listOf(new Part.Text(BACKGROUND_PREFIX + str4)), Author.Mika, true)) : null;
        list2 = listPlus == null ? list : listPlus;
        str2 = str;
        chatModel = this.model;
        if (!(chatModel instanceof StreamingChatModel)) {
            List<ToolSpec> list4 = this.tools;
            anonymousClass2.L$0 = replyContext2;
            anonymousClass2.L$1 = null;
            anonymousClass2.L$2 = null;
            anonymousClass2.label = 2;
            objRenderBackground = chatModel.complete(str2, list2, list4, anonymousClass2);
            if (objRenderBackground == coroutine_suspended) {
                return coroutine_suspended;
            }
            replyContext3 = replyContext2;
            modelReply = (ModelReply) objRenderBackground;
            List<Part> parts4 = modelReply.getParts();
            arrayList = new ArrayList();
            while (r2.hasNext()) {
                if (obj2 instanceof Part.Text) {
                    arrayList.add(obj2);
                }
            }
            String strJoinToString$default4 = CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.frontdesk.LlmBrain$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj3) {
                    return LlmBrain.complete$lambda$17((Part.Text) obj3);
                }
            }, 30, null);
            if (StringsKt.isBlank(strJoinToString$default4)) {
            }
            if (str3 != null) {
                anonymousClass2.L$0 = modelReply;
                anonymousClass2.label = 3;
                if (replyContext3.say(str3, anonymousClass2) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                modelReply2 = modelReply;
                modelReply = modelReply2;
            }
            return modelReply.getParts();
        }
        AnonymousClass6 anonymousClass7 = new AnonymousClass6(str2, list2, replyContext2, null);
        anonymousClass2.L$0 = null;
        anonymousClass2.L$1 = null;
        anonymousClass2.L$2 = null;
        anonymousClass2.label = 4;
        objRenderBackground = CoroutineScopeKt.coroutineScope(anonymousClass7, anonymousClass2);
        if (objRenderBackground == coroutine_suspended) {
            return coroutine_suspended;
        }
        return objRenderBackground;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence complete$lambda$16$lambda$14(Part.Text it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence complete$lambda$17(Part.Text it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.frontdesk.LlmBrain$complete$6, reason: invalid class name */
    /* JADX INFO: compiled from: DeskBrain.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/wangzan101/mika/core/model/Part;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.frontdesk.LlmBrain$complete$6", f = "DeskBrain.kt", i = {0, 0, 0, 1, 1, 2}, l = {181, 185, 188}, m = "invokeSuspend", n = {"texts", "spoken", "speaker", "spoken", TaskService.KEY_REPLY, TaskService.KEY_REPLY}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$0"})
    static final class AnonymousClass6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Part>>, Object> {
        final /* synthetic */ ReplyContext $ctx;
        final /* synthetic */ List<Message> $messages;
        final /* synthetic */ String $prompt;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass6(String str, List<Message> list, ReplyContext replyContext, Continuation<? super AnonymousClass6> continuation) {
            super(2, continuation);
            this.$prompt = str;
            this.$messages = list;
            this.$ctx = replyContext;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass6 anonymousClass6 = LlmBrain.this.new AnonymousClass6(this.$prompt, this.$messages, this.$ctx, continuation);
            anonymousClass6.L$0 = obj;
            return anonymousClass6;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends Part>> continuation) {
            return ((AnonymousClass6) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:24:0x00b7 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:25:0x00b8  */
        /* JADX WARN: Code duplicated, block: B:29:0x00d1  */
        /* JADX WARN: Code duplicated, block: B:34:0x0100  */
        /* JADX WARN: Code duplicated, block: B:38:0x0125 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:39:0x0126  */
        /* JADX WARN: Code duplicated, block: B:56:0x00d9 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:58:0x00cb A[SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Channel channel;
            Object objCompleteStreaming;
            Channel channel2;
            Job job;
            Ref.IntRef intRef;
            ModelReply modelReply;
            Ref.IntRef intRef2;
            ModelReply modelReply2;
            ArrayList arrayList;
            String strJoinToString$default;
            ReplyContext replyContext;
            String strSubstring;
            ModelReply modelReply3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    job = (Job) this.L$2;
                    intRef = (Ref.IntRef) this.L$1;
                    channel = (Channel) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        channel2 = channel;
                        objCompleteStreaming = obj;
                        try {
                            modelReply = (ModelReply) objCompleteStreaming;
                            SendChannel.DefaultImpls.close$default(channel2, null, 1, null);
                            this.L$0 = intRef;
                            this.L$1 = modelReply;
                            this.L$2 = null;
                            this.label = 2;
                            if (job.join(this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            intRef2 = intRef;
                            modelReply2 = modelReply;
                            List<Part> parts = modelReply2.getParts();
                            arrayList = new ArrayList();
                            for (Object obj2 : parts) {
                                if (obj2 instanceof Part.Text) {
                                    arrayList.add(obj2);
                                }
                            }
                            strJoinToString$default = CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.frontdesk.LlmBrain$complete$6$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj3) {
                                    return LlmBrain.AnonymousClass6.invokeSuspend$lambda$1((Part.Text) obj3);
                                }
                            }, 30, null);
                            if (strJoinToString$default.length() > intRef2.element) {
                                replyContext = this.$ctx;
                                strSubstring = strJoinToString$default.substring(intRef2.element);
                                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                this.L$0 = modelReply2;
                                this.L$1 = null;
                                this.label = 3;
                                if (replyContext.say(strSubstring, this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                modelReply3 = modelReply2;
                            }
                        } catch (Throwable th) {
                            th = th;
                            channel = channel2;
                            SendChannel.DefaultImpls.close$default(channel, null, 1, null);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        SendChannel.DefaultImpls.close$default(channel, null, 1, null);
                        throw th;
                    }
                } else if (i == 2) {
                    modelReply2 = (ModelReply) this.L$1;
                    intRef2 = (Ref.IntRef) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    List<Part> parts2 = modelReply2.getParts();
                    arrayList = new ArrayList();
                    while (r5.hasNext()) {
                        if (obj2 instanceof Part.Text) {
                            arrayList.add(obj2);
                        }
                    }
                    strJoinToString$default = CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.frontdesk.LlmBrain$complete$6$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return LlmBrain.AnonymousClass6.invokeSuspend$lambda$1((Part.Text) obj3);
                        }
                    }, 30, null);
                    if (strJoinToString$default.length() > intRef2.element && !StringsKt.isBlank(strJoinToString$default)) {
                        replyContext = this.$ctx;
                        strSubstring = strJoinToString$default.substring(intRef2.element);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        this.L$0 = modelReply2;
                        this.L$1 = null;
                        this.label = 3;
                        if (replyContext.say(strSubstring, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        modelReply3 = modelReply2;
                    }
                } else {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    modelReply3 = (ModelReply) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                modelReply2 = modelReply3;
            } else {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                final Channel channelChannel$default = ChannelKt.Channel$default(-1, null, null, 6, null);
                Ref.IntRef intRef3 = new Ref.IntRef();
                Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new LlmBrain$complete$6$speaker$1(channelChannel$default, intRef3, this.$ctx, null), 3, null);
                try {
                    this.L$0 = channelChannel$default;
                    this.L$1 = intRef3;
                    this.L$2 = jobLaunch$default;
                    this.label = 1;
                    objCompleteStreaming = ((StreamingChatModel) LlmBrain.this.model).completeStreaming(this.$prompt, this.$messages, LlmBrain.this.tools, new Function1() { // from class: com.wangzan101.mika.core.frontdesk.LlmBrain$complete$6$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return LlmBrain.AnonymousClass6.invokeSuspend$lambda$0(channelChannel$default, (String) obj3);
                        }
                    }, this);
                    if (objCompleteStreaming == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    channel2 = channelChannel$default;
                    job = jobLaunch$default;
                    intRef = intRef3;
                    modelReply = (ModelReply) objCompleteStreaming;
                    SendChannel.DefaultImpls.close$default(channel2, null, 1, null);
                    this.L$0 = intRef;
                    this.L$1 = modelReply;
                    this.L$2 = null;
                    this.label = 2;
                    if (job.join(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    intRef2 = intRef;
                    modelReply2 = modelReply;
                    List<Part> parts3 = modelReply2.getParts();
                    arrayList = new ArrayList();
                    while (r5.hasNext()) {
                        if (obj2 instanceof Part.Text) {
                            arrayList.add(obj2);
                        }
                    }
                    strJoinToString$default = CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.frontdesk.LlmBrain$complete$6$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return LlmBrain.AnonymousClass6.invokeSuspend$lambda$1((Part.Text) obj3);
                        }
                    }, 30, null);
                    if (strJoinToString$default.length() > intRef2.element) {
                        replyContext = this.$ctx;
                        strSubstring = strJoinToString$default.substring(intRef2.element);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        this.L$0 = modelReply2;
                        this.L$1 = null;
                        this.label = 3;
                        if (replyContext.say(strSubstring, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        modelReply3 = modelReply2;
                        modelReply2 = modelReply3;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    channel = channelChannel$default;
                    SendChannel.DefaultImpls.close$default(channel, null, 1, null);
                    throw th;
                }
            }
            return modelReply2.getParts();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(Channel channel, String str) {
            channel.mo11252trySendJP2dKIU(str);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence invokeSuspend$lambda$1(Part.Text text) {
            return text.getText();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object renderBackground(DeskBackground deskBackground, String str, Continuation<? super String> continuation) {
        C13661 c13661;
        if (continuation instanceof C13661) {
            c13661 = (C13661) continuation;
            if ((c13661.label & Integer.MIN_VALUE) != 0) {
                c13661.label -= Integer.MIN_VALUE;
            } else {
                c13661 = new C13661(continuation);
            }
        } else {
            c13661 = new C13661(continuation);
        }
        Object objRender = c13661.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c13661.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objRender);
                c13661.label = 1;
                objRender = deskBackground.render(str, c13661);
                if (objRender == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objRender);
            }
            return (String) objRender;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            this.log.invoke("desk background dropped: " + Reflection.getOrCreateKotlinClass(e2.getClass()).getSimpleName() + ": " + e2.getMessage());
            return null;
        }
    }

    private final void addUser(String text, Author author) {
        synchronized (this.lock) {
            addText(this.history, Role.User, text, author);
            trim();
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void add(Message message) {
        synchronized (this.lock) {
            this.history.add(message);
            trim();
            Unit unit = Unit.INSTANCE;
        }
    }

    private final void trim() {
        synchronized (this.lock) {
            while (this.history.size() > this.maxMessages) {
                this.history.remove(0);
                while (!this.history.isEmpty() && (((Message) CollectionsKt.first((List) this.history)).getRole() != Role.User || ((Message) CollectionsKt.first((List) this.history)).getAuthor() != Author.User)) {
                    this.history.remove(0);
                }
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: DeskBrain.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/wangzan101/mika/core/frontdesk/LlmBrain$Companion;", "", "<init>", "()V", "BACKGROUND_PREFIX", "", "SPOKEN_STYLE", "toolSpec", "Lcom/wangzan101/mika/core/model/ToolSpec;", "tool", "Lkotlinx/serialization/json/JsonObject;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ToolSpec toolSpec(JsonObject tool) {
            Intrinsics.checkNotNullParameter(tool, "tool");
            return new ToolSpec(StringsKt.trim(String.valueOf(tool.get("name")), '\"'), StringsKt.trim(String.valueOf(tool.get("description")), '\"'), String.valueOf(tool.get("parameters")));
        }
    }
}
