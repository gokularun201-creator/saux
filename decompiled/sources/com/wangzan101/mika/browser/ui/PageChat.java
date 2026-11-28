package com.wangzan101.mika.browser.ui;

import android.content.Context;
import android.util.Log;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.MikaApp;
import com.wangzan101.mika.browser.PageAskMode;
import com.wangzan101.mika.browser.PageAskModel;
import com.wangzan101.mika.browser.PageConversations;
import com.wangzan101.mika.browser.UserBrowser;
import com.wangzan101.mika.cap.web.LazyWebPort;
import com.wangzan101.mika.capsule.CapsuleCards;
import com.wangzan101.mika.capsule.CapsuleModel;
import com.wangzan101.mika.capsule.CapsuleRun;
import com.wangzan101.mika.capsule.CapsuleThreads;
import com.wangzan101.mika.capsule.CardActions;
import com.wangzan101.mika.capsule.CardContent;
import com.wangzan101.mika.capsule.CardRun;
import com.wangzan101.mika.capsule.ChatThread;
import com.wangzan101.mika.capsule.PastTurn;
import com.wangzan101.mika.chat.ConversationStore;
import com.wangzan101.mika.chat.ConversationSummary;
import com.wangzan101.mika.chat.PageOrigin;
import com.wangzan101.mika.chat.ui.ChatViewModel;
import com.wangzan101.mika.chat.ui.Exchange;
import com.wangzan101.mika.chat.ui.ExchangeStatus;
import com.wangzan101.mika.chat.ui.FollowUpMode;
import com.wangzan101.mika.chat.ui.StepRow;
import com.wangzan101.mika.core.agent.AttachedPage;
import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.core.agent.Turn;
import com.wangzan101.mika.core.assembly.TaskToolsKt;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.run.record.RunEvent;
import com.wangzan101.mika.core.tool.ToolsKt;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.takeover.Takeover;
import com.wangzan101.mika.task.ConfirmationNotifier;
import com.wangzan101.mika.task.TaskRun;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.ui.ToolLabels;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: BrowserPageAsk.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u008d\u00012\u00020\u0001:\u0002\u008d\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010o\u001a\u00020p2\b\u0010q\u001a\u0004\u0018\u00010\u0018J\b\u0010r\u001a\u00020pH\u0002J\u000e\u0010s\u001a\u00020p2\u0006\u0010t\u001a\u00020\u0018J\u0006\u0010u\u001a\u00020pJ\u001c\u0010v\u001a\u00020p2\b\u0010w\u001a\u0004\u0018\u00010\u00182\b\u0010\"\u001a\u0004\u0018\u00010\u0018H\u0002J\u0016\u0010x\u001a\u00020p2\u0006\u0010w\u001a\u00020\u0018H\u0082@¢\u0006\u0002\u0010yJ&\u0010z\u001a\u00020e2\u0006\u0010{\u001a\u00020[2\u0006\u0010|\u001a\u00020c2\f\u0010}\u001a\b\u0012\u0004\u0012\u00020~0SH\u0002J\u001b\u0010\u007f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180S2\t\u0010\u0080\u0001\u001a\u0004\u0018\u00010EH\u0002J\u0011\u0010\u0081\u0001\u001a\u00020p2\u0006\u0010w\u001a\u00020\u0018H\u0002J\t\u0010\u0082\u0001\u001a\u00020pH\u0002J\u0012\u0010\u0083\u0001\u001a\u00020\u00182\u0007\u0010\u0084\u0001\u001a\u00020\u0018H\u0002J-\u0010\u0089\u0001\u001a\u00020p2\b\u0010w\u001a\u0004\u0018\u00010\u00182\b\u0010F\u001a\u0004\u0018\u00010E2\b\u0010M\u001a\u0004\u0018\u00010LH\u0001¢\u0006\u0003\b\u008a\u0001J\u0007\u0010\u008b\u0001\u001a\u00020pJ\u0007\u0010\u008c\u0001\u001a\u00020pR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R*\u0010\u0016\u001a\u001e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180\u0017j\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0018`\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R/\u0010\u001b\u001a\u0004\u0018\u00010\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u00188F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR/\u0010\"\u001a\u0004\u0018\u00010\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u00188F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b%\u0010!\u001a\u0004\b#\u0010\u001d\"\u0004\b$\u0010\u001fR+\u0010'\u001a\u00020&2\u0006\u0010\u001a\u001a\u00020&8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b,\u0010!\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R+\u0010-\u001a\u00020&2\u0006\u0010\u001a\u001a\u00020&8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b0\u0010!\u001a\u0004\b.\u0010)\"\u0004\b/\u0010+R+\u00101\u001a\u00020&2\u0006\u0010\u001a\u001a\u00020&8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b4\u0010!\u001a\u0004\b2\u0010)\"\u0004\b3\u0010+R+\u00105\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00188F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b8\u0010!\u001a\u0004\b6\u0010\u001d\"\u0004\b7\u0010\u001fR/\u00109\u001a\u0004\u0018\u00010\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u00188F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b<\u0010!\u001a\u0004\b:\u0010\u001d\"\u0004\b;\u0010\u001fR+\u0010>\u001a\u00020=2\u0006\u0010\u001a\u001a\u00020=8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR/\u0010F\u001a\u0004\u0018\u00010E2\b\u0010\u001a\u001a\u0004\u0018\u00010E8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bK\u0010!\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR/\u0010M\u001a\u0004\u0018\u00010L2\b\u0010\u001a\u001a\u0004\u0018\u00010L8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bR\u0010!\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR;\u0010T\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180S2\u000e\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180S8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bY\u0010!\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\u0010\u0010Z\u001a\u0004\u0018\u00010[X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\\\u001a\n\u0012\u0004\u0012\u00020]\u0018\u00010SX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u00020=X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010_\u001a\u0004\u0018\u00010`X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010a\u001a\u0004\u0018\u00010`X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010b\u001a\u0004\u0018\u00010cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010d\u001a\u0004\u0018\u00010eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010f\u001a\u0004\u0018\u00010c8F¢\u0006\u0006\u001a\u0004\bg\u0010hR\u0011\u0010i\u001a\u00020j8F¢\u0006\u0006\u001a\u0004\bk\u0010lR\u0013\u0010m\u001a\u0004\u0018\u00010\u00188F¢\u0006\u0006\u001a\u0004\bn\u0010\u001dR\u0015\u0010\u0085\u0001\u001a\u00030\u0086\u0001¢\u0006\n\n\u0000\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001¨\u0006\u008e\u0001"}, d2 = {"Lcom/wangzan101/mika/browser/ui/PageChat;", "", "context", "Landroid/content/Context;", LazyWebPort.UNAVAILABLE, "Lcom/wangzan101/mika/browser/UserBrowser;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "(Landroid/content/Context;Lcom/wangzan101/mika/browser/UserBrowser;Lkotlinx/coroutines/CoroutineScope;)V", KnowledgeIndex.APP, "Lcom/wangzan101/mika/MikaApp;", "store", "Lcom/wangzan101/mika/chat/ConversationStore;", ProviderStore.USE_MODEL, "Lcom/wangzan101/mika/capsule/CapsuleModel;", "toolLabels", "Lcom/wangzan101/mika/ui/ToolLabels;", "getToolLabels", "()Lcom/wangzan101/mika/ui/ToolLabels;", "toolLabels$delegate", "Lkotlin/Lazy;", "appLabels", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "<set-?>", TerminalActivity.EXTRA_CONVERSATION, "getConversationId", "()Ljava/lang/String;", "setConversationId", "(Ljava/lang/String;)V", "conversationId$delegate", "Landroidx/compose/runtime/MutableState;", TerminalActivity.EXTRA_TITLE, "getTitle", "setTitle", "title$delegate", "", "started", "getStarted", "()Z", "setStarted", "(Z)V", "started$delegate", "fresh", "getFresh", "setFresh", "fresh$delegate", AbstractCircuitBreaker.PROPERTY_NAME, "getOpen", "setOpen", "open$delegate", "draft", "getDraft", "setDraft", "draft$delegate", "selection", "getSelection", "setSelection", "selection$delegate", "", "focusAsk", "getFocusAsk", "()I", "setFocusAsk", "(I)V", "focusAsk$delegate", "Landroidx/compose/runtime/MutableIntState;", "Lcom/wangzan101/mika/capsule/CardRun;", "card", "getCard", "()Lcom/wangzan101/mika/capsule/CardRun;", "setCard", "(Lcom/wangzan101/mika/capsule/CardRun;)V", "card$delegate", "Lcom/wangzan101/mika/capsule/ChatThread;", "thread", "getThread", "()Lcom/wangzan101/mika/capsule/ChatThread;", "setThread", "(Lcom/wangzan101/mika/capsule/ChatThread;)V", "thread$delegate", "", "stepTags", "getStepTags", "()Ljava/util/List;", "setStepTags", "(Ljava/util/List;)V", "stepTags$delegate", "run", "Lcom/wangzan101/mika/task/TaskRun;", "past", "Lcom/wangzan101/mika/capsule/PastTurn;", "shown", "watching", "Lkotlinx/coroutines/Job;", "loading", "lastState", "Lcom/wangzan101/mika/core/agent/TaskState;", "exchange", "Lcom/wangzan101/mika/chat/ui/Exchange;", "state", "getState", "()Lcom/wangzan101/mika/core/agent/TaskState;", "mode", "Lcom/wangzan101/mika/browser/PageAskMode;", "getMode", "()Lcom/wangzan101/mika/browser/PageAskMode;", "target", "getTarget", "onPage", "", ImagesContract.URL, "reset", "askAbout", "text", "send", "follow", "id", "watch", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "exchangeOf", "r", "s", "acts", "Lcom/wangzan101/mika/core/run/record/RunEvent$Activity;", "tagsOf", "c", "loadPast", "rebuild", "appLabel", "pkg", "actions", "Lcom/wangzan101/mika/capsule/CardActions;", "getActions", "()Lcom/wangzan101/mika/capsule/CardActions;", "show", "show$app_release", "handBack", "touched", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PageChat {
    public static final int $stable = 0;
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final String SITE_PREFIX = "网站 ";

    @Deprecated
    public static final String TAG = "MikaPageChat";
    private final CardActions actions;
    private final MikaApp app;
    private final HashMap<String, String> appLabels;
    private final UserBrowser browser;

    /* JADX INFO: renamed from: card$delegate, reason: from kotlin metadata */
    private final MutableState card;
    private final Context context;

    /* JADX INFO: renamed from: conversationId$delegate, reason: from kotlin metadata */
    private final MutableState conversationId;

    /* JADX INFO: renamed from: draft$delegate, reason: from kotlin metadata */
    private final MutableState draft;
    private Exchange exchange;

    /* JADX INFO: renamed from: focusAsk$delegate, reason: from kotlin metadata */
    private final MutableIntState focusAsk;

    /* JADX INFO: renamed from: fresh$delegate, reason: from kotlin metadata */
    private final MutableState fresh;
    private TaskState lastState;
    private Job loading;
    private final CapsuleModel model;

    /* JADX INFO: renamed from: open$delegate, reason: from kotlin metadata */
    private final MutableState open;
    private List<PastTurn> past;
    private TaskRun run;
    private final CoroutineScope scope;

    /* JADX INFO: renamed from: selection$delegate, reason: from kotlin metadata */
    private final MutableState selection;
    private int shown;

    /* JADX INFO: renamed from: started$delegate, reason: from kotlin metadata */
    private final MutableState started;

    /* JADX INFO: renamed from: stepTags$delegate, reason: from kotlin metadata */
    private final MutableState stepTags;
    private final ConversationStore store;

    /* JADX INFO: renamed from: thread$delegate, reason: from kotlin metadata */
    private final MutableState thread;

    /* JADX INFO: renamed from: title$delegate, reason: from kotlin metadata */
    private final MutableState title;

    /* JADX INFO: renamed from: toolLabels$delegate, reason: from kotlin metadata */
    private final Lazy toolLabels;
    private Job watching;

    /* JADX WARN: Multi-variable type inference failed */
    public PageChat(Context context, UserBrowser browser, CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(browser, "browser");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.context = context;
        this.browser = browser;
        this.scope = scope;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
        this.app = (MikaApp) applicationContext;
        this.store = ConversationStore.INSTANCE.shared(context);
        this.model = new CapsuleModel(null, 1, null == true ? 1 : 0);
        this.toolLabels = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.browser.ui.PageChat$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PageChat.toolLabels_delegate$lambda$0();
            }
        });
        this.appLabels = new HashMap<>();
        this.conversationId = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.title = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.started = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.fresh = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.open = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.draft = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
        this.selection = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.focusAsk = SnapshotIntStateKt.mutableIntStateOf(0);
        this.card = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.thread = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.stepTags = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
        this.shown = 10;
        this.actions = new CardActions() { // from class: com.wangzan101.mika.browser.ui.PageChat$actions$1
            @Override // com.wangzan101.mika.capsule.CardActions
            public void captureScreen() {
            }

            @Override // com.wangzan101.mika.capsule.CardActions
            public void dropScreen() {
            }

            @Override // com.wangzan101.mika.capsule.CardActions
            public void openInput() {
            }

            @Override // com.wangzan101.mika.capsule.CardActions
            public void zoom(boolean on) {
            }

            @Override // com.wangzan101.mika.capsule.CardActions
            public void askQuit() {
                CardActions.DefaultImpls.askQuit(this);
            }

            @Override // com.wangzan101.mika.capsule.CardActions
            public void cancelQuit() {
                CardActions.DefaultImpls.cancelQuit(this);
            }

            @Override // com.wangzan101.mika.capsule.CardActions
            public void closeKeptPage() {
                CardActions.DefaultImpls.closeKeptPage(this);
            }

            @Override // com.wangzan101.mika.capsule.CardActions
            public void hideCapsule() {
                CardActions.DefaultImpls.hideCapsule(this);
            }

            @Override // com.wangzan101.mika.capsule.CardActions
            public void quit() {
                CardActions.DefaultImpls.quit(this);
            }

            @Override // com.wangzan101.mika.capsule.CardActions
            public void setFollowUpMode(FollowUpMode followUpMode) {
                CardActions.DefaultImpls.setFollowUpMode(this, followUpMode);
            }

            @Override // com.wangzan101.mika.capsule.CardActions
            public void teach() {
                CardActions.DefaultImpls.teach(this);
            }

            @Override // com.wangzan101.mika.capsule.CardActions
            public void voiceChat() {
                CardActions.DefaultImpls.voiceChat(this);
            }

            @Override // com.wangzan101.mika.capsule.CardActions
            public void collapse() {
                this.this$0.setOpen(false);
            }

            @Override // com.wangzan101.mika.capsule.CardActions
            public void stop(String runKey) {
                Intrinsics.checkNotNullParameter(runKey, "runKey");
                TaskService.INSTANCE.cancel(this.this$0.context, runKey);
            }

            @Override // com.wangzan101.mika.capsule.CardActions
            public void takeOver(String runKey) {
                Takeover takeover;
                Intrinsics.checkNotNullParameter(runKey, "runKey");
                TaskService.Companion companion = TaskService.INSTANCE;
                Context context2 = this.this$0.context;
                TaskRun taskRun = this.this$0.run;
                companion.takeOver(context2, (taskRun == null || (takeover = taskRun.getTakeover()) == null) ? null : Integer.valueOf(takeover.getWaitKey()), runKey);
            }

            @Override // com.wangzan101.mika.capsule.CardActions
            public void resume(String runKey) {
                Intrinsics.checkNotNullParameter(runKey, "runKey");
                TaskService.INSTANCE.resume(this.this$0.context, runKey);
            }

            @Override // com.wangzan101.mika.capsule.CardActions
            public void answer(String runKey, String text) {
                Intrinsics.checkNotNullParameter(runKey, "runKey");
                Intrinsics.checkNotNullParameter(text, "text");
                TaskService.INSTANCE.answer(this.this$0.context, text, runKey);
            }

            @Override // com.wangzan101.mika.capsule.CardActions
            public void approve(String runKey, int requestKey) {
                Intrinsics.checkNotNullParameter(runKey, "runKey");
                TaskService.INSTANCE.approve(this.this$0.context, requestKey, runKey);
            }

            @Override // com.wangzan101.mika.capsule.CardActions
            public void decline(String runKey, int requestKey) {
                Intrinsics.checkNotNullParameter(runKey, "runKey");
                TaskService.INSTANCE.decline(this.this$0.context, requestKey, runKey);
            }

            @Override // com.wangzan101.mika.capsule.CardActions
            public void openMika(String conversationId) {
                Object objM9749constructorimpl;
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                PageChat pageChat = this.this$0;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    PageChat$actions$1 pageChat$actions$1 = this;
                    pageChat.context.startActivity(TaskService.INSTANCE.openAppIntent$app_release(pageChat.context, conversationId));
                    objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
                Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
                if (thM9752exceptionOrNullimpl != null) {
                    Log.w(PageChat.TAG, "could not open the conversation", thM9752exceptionOrNullimpl);
                }
            }

            @Override // com.wangzan101.mika.capsule.CardActions
            public void draft(String text) {
                Intrinsics.checkNotNullParameter(text, "text");
                this.this$0.setDraft(text);
            }

            @Override // com.wangzan101.mika.capsule.CardActions
            public void send() {
                this.this$0.send();
            }

            @Override // com.wangzan101.mika.capsule.CardActions
            public void freshChat(boolean fresh) {
                this.this$0.setFresh(fresh);
            }

            @Override // com.wangzan101.mika.capsule.CardActions
            public void loadEarlier() {
                String conversationId = this.this$0.getConversationId();
                if (conversationId == null) {
                    return;
                }
                List list = this.this$0.past;
                if ((list != null ? list.size() : 0) < this.this$0.shown) {
                    return;
                }
                this.this$0.shown += 10;
                this.this$0.loadPast(conversationId);
            }
        };
    }

    private final ToolLabels getToolLabels() {
        return (ToolLabels) this.toolLabels.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ToolLabels toolLabels_delegate$lambda$0() {
        return new ToolLabels(TaskToolsKt.knownTools(), null, 2, null);
    }

    private final void setConversationId(String str) {
        this.conversationId.setValue(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getConversationId() {
        return (String) this.conversationId.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setTitle(String str) {
        this.title.setValue(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getTitle() {
        return (String) this.title.getValue();
    }

    private final void setStarted(boolean z) {
        this.started.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getStarted() {
        return ((Boolean) this.started.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getFresh() {
        return ((Boolean) this.fresh.getValue()).booleanValue();
    }

    public final void setFresh(boolean z) {
        this.fresh.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getOpen() {
        return ((Boolean) this.open.getValue()).booleanValue();
    }

    public final void setOpen(boolean z) {
        this.open.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getDraft() {
        return (String) this.draft.getValue();
    }

    public final void setDraft(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.draft.setValue(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getSelection() {
        return (String) this.selection.getValue();
    }

    public final void setSelection(String str) {
        this.selection.setValue(str);
    }

    private final void setFocusAsk(int i) {
        this.focusAsk.setIntValue(i);
    }

    public final int getFocusAsk() {
        return this.focusAsk.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCard(CardRun cardRun) {
        this.card.setValue(cardRun);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final CardRun getCard() {
        return (CardRun) this.card.getValue();
    }

    private final void setThread(ChatThread chatThread) {
        this.thread.setValue(chatThread);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ChatThread getThread() {
        return (ChatThread) this.thread.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setStepTags(List<String> list) {
        this.stepTags.setValue(list);
    }

    public final List<String> getStepTags() {
        return (List) this.stepTags.getValue();
    }

    public final TaskState getState() {
        CapsuleRun run;
        CardRun card = getCard();
        if (card == null || (run = card.getRun()) == null) {
            return null;
        }
        return run.getState();
    }

    public final PageAskMode getMode() {
        PageAskModel pageAskModel = PageAskModel.INSTANCE;
        TaskState state = getState();
        if (state == null || !TaskService.INSTANCE.isActive$app_release(state)) {
            state = null;
        }
        return pageAskModel.mode(state, getOpen());
    }

    public final String getTarget() {
        if (getFresh()) {
            return null;
        }
        return getConversationId();
    }

    public final void onPage(String url) {
        if (url == null) {
            reset();
        } else {
            if (getStarted()) {
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C08171(url, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.browser.ui.PageChat$onPage$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BrowserPageAsk.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.browser.ui.PageChat$onPage$1", f = "BrowserPageAsk.kt", i = {}, l = {202}, m = "invokeSuspend", n = {}, s = {})
    static final class C08171 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08171(String str, Continuation<? super C08171> continuation) {
            super(2, continuation);
            this.$url = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PageChat.this.new C08171(this.$url, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C08171) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = BuildersKt.withContext(Dispatchers.getIO(), new PageChat$onPage$1$pick$1(PageChat.this, this.$url, null), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            ConversationSummary conversationSummary = (ConversationSummary) obj;
            if (PageChat.this.getStarted()) {
                return Unit.INSTANCE;
            }
            PageChat.this.follow(conversationSummary != null ? conversationSummary.getId() : null, conversationSummary != null ? conversationSummary.getTitle() : null);
            return Unit.INSTANCE;
        }
    }

    private final void reset() {
        setStarted(false);
        setFresh(false);
        setOpen(false);
        setSelection(null);
        follow(null, null);
    }

    public final void askAbout(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        setSelection(AttachedPage.INSTANCE.clip(text));
        setFocusAsk(getFocusAsk() + 1);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x008f  */
    public final void send() {
        AttachedPage.Page pagePageInfo;
        String str;
        String string = StringsKt.trim((CharSequence) getDraft()).toString();
        String selection = getSelection();
        TaskRun taskRun = this.run;
        TaskRun taskRun2 = (taskRun != null && TaskService.INSTANCE.isActive$app_release(taskRun.getState().getValue()) && Intrinsics.areEqual(taskRun.getConversationId(), getTarget())) ? taskRun : null;
        if (taskRun2 != null) {
            String str2 = string;
            if (str2.length() == 0 && selection == null) {
                return;
            }
            if (taskRun2.getState().getValue() instanceof TaskState.WaitingInput) {
                TaskService.Companion companion = TaskService.INSTANCE;
                Context context = this.context;
                if (str2.length() == 0) {
                    if (selection == null) {
                        selection = "";
                    }
                    str2 = selection;
                }
                companion.answer(context, str2, taskRun2.getKey());
            } else {
                if (selection == null) {
                    str = string;
                } else {
                    AttachedPage.Page pagePageInfo2 = this.browser.pageInfo();
                    String strCompose = pagePageInfo2 != null ? AttachedPage.INSTANCE.compose(AttachedPage.Page.copy$default(pagePageInfo2, null, null, selection, 3, null), string) : null;
                    if (strCompose == null) {
                        str = string;
                    } else {
                        str = strCompose;
                    }
                }
                TaskService.INSTANCE.start(this.context, str, (16 & 4) != 0 ? null : taskRun2.getConversationId(), (16 & 8) != 0 ? null : UUID.randomUUID().toString(), (16 & 16) != 0 ? null : null);
            }
            setDraft("");
            setSelection(null);
            return;
        }
        if ((string.length() == 0 && selection == null) || (pagePageInfo = this.browser.pageInfo()) == null) {
            return;
        }
        String target = getTarget();
        if (target == null) {
            target = this.store.newConversation();
        }
        String str3 = target;
        PageOrigin pageOriginOrigin = PageConversations.INSTANCE.origin(pagePageInfo.getUrl(), pagePageInfo.getTitle());
        this.browser.lend(str3);
        TaskService.INSTANCE.start(this.context, AttachedPage.INSTANCE.compose(AttachedPage.Page.copy$default(pagePageInfo, null, null, selection, 3, null), string), (16 & 4) != 0 ? null : str3, (16 & 8) != 0 ? null : null, (16 & 16) != 0 ? null : null);
        if (pageOriginOrigin != null) {
            BuildersKt__Builders_commonKt.launch$default(this.scope, Dispatchers.getIO(), null, new C08182(str3, pageOriginOrigin, null), 2, null);
        }
        setDraft("");
        setSelection(null);
        setFresh(false);
        setStarted(true);
        setOpen(true);
        follow(str3, Intrinsics.areEqual(str3, getConversationId()) ? getTitle() : null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.browser.ui.PageChat$send$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BrowserPageAsk.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.browser.ui.PageChat$send$2", f = "BrowserPageAsk.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C08182 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $id;
        final /* synthetic */ PageOrigin $origin;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08182(String str, PageOrigin pageOrigin, Continuation<? super C08182> continuation) {
            super(2, continuation);
            this.$id = str;
            this.$origin = pageOrigin;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C08182 c08182 = PageChat.this.new C08182(this.$id, this.$origin, continuation);
            c08182.L$0 = obj;
            return c08182;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C08182) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            PageChat pageChat = PageChat.this;
            String str = this.$id;
            PageOrigin pageOrigin = this.$origin;
            try {
                Result.Companion companion = Result.INSTANCE;
                Result.m9749constructorimpl(Boxing.boxBoolean(pageChat.store.setPageOrigin(str, pageOrigin)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void follow(String id, String title) {
        setTitle(title);
        if (!Intrinsics.areEqual(id, getConversationId()) || this.watching == null) {
            setConversationId(id);
            this.past = null;
            this.shown = 10;
            setCard(null);
            setThread(null);
            this.run = null;
            this.exchange = null;
            this.lastState = null;
            Job job = this.watching;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            if (id == null) {
                this.watching = null;
            } else {
                loadPast(id);
                this.watching = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C08151(id, null), 3, null);
            }
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.browser.ui.PageChat$follow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BrowserPageAsk.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.browser.ui.PageChat$follow$1", f = "BrowserPageAsk.kt", i = {}, l = {275}, m = "invokeSuspend", n = {}, s = {})
    static final class C08151 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $id;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08151(String str, Continuation<? super C08151> continuation) {
            super(2, continuation);
            this.$id = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C08151 c08151 = PageChat.this.new C08151(this.$id, continuation);
            c08151.L$0 = obj;
            return c08151;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C08151) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.browser.ui.PageChat$follow$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: BrowserPageAsk.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.browser.ui.PageChat$follow$1$1", f = "BrowserPageAsk.kt", i = {}, l = {274}, m = "invokeSuspend", n = {}, s = {})
        static final class C01311 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $id;
            int label;
            final /* synthetic */ PageChat this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C01311(PageChat pageChat, String str, Continuation<? super C01311> continuation) {
                super(2, continuation);
                this.this$0 = pageChat;
                this.$id = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C01311(this.this$0, this.$id, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C01311) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    SharedFlow<String> changes = this.this$0.store.getChanges();
                    final String str = this.$id;
                    final PageChat pageChat = this.this$0;
                    this.label = 1;
                    if (changes.collect(new FlowCollector() { // from class: com.wangzan101.mika.browser.ui.PageChat.follow.1.1.1
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((String) obj2, (Continuation<? super Unit>) continuation);
                        }

                        public final Object emit(String str2, Continuation<? super Unit> continuation) {
                            if (Intrinsics.areEqual(str2, str)) {
                                pageChat.loadPast(str);
                            }
                            return Unit.INSTANCE;
                        }
                    }, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                throw new KotlinNothingValueException();
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BuildersKt__Builders_commonKt.launch$default((CoroutineScope) this.L$0, null, null, new C01311(PageChat.this, this.$id, null), 3, null);
                this.label = 1;
                if (PageChat.this.watch(this.$id, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object watch(final String str, Continuation<? super Unit> continuation) {
        final StateFlow<List<TaskRun>> runs = this.app.getTaskState().getRuns();
        Object objCollect = FlowKt.transformLatest(new Flow<TaskRun>() { // from class: com.wangzan101.mika.browser.ui.PageChat$watch$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super TaskRun> flowCollector, Continuation continuation2) {
                Object objCollect2 = runs.collect(new AnonymousClass2(flowCollector, str), continuation2);
                return objCollect2 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect2 : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.wangzan101.mika.browser.ui.PageChat$watch$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ String $id$inlined;
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.wangzan101.mika.browser.ui.PageChat$watch$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.wangzan101.mika.browser.ui.PageChat$watch$$inlined$map$1$2", f = "BrowserPageAsk.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector, String str) {
                    this.$this_unsafeFlow = flowCollector;
                    this.$id$inlined = str;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                 */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    T next;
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
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = anonymousClass1.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        Iterator<T> it = ((List) obj).iterator();
                        do {
                            if (!it.hasNext()) {
                                next = (T) null;
                                break;
                            }
                            next = it.next();
                        } while (!Intrinsics.areEqual(((TaskRun) next).getConversationId(), this.$id$inlined));
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(next, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }
        }, new PageChat$watch$$inlined$flatMapLatest$1(null, this)).collect(new FlowCollector() { // from class: com.wangzan101.mika.browser.ui.PageChat.watch.4
            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation2) {
                return emit((Pair<TaskRun, CapsuleRun>) obj, (Continuation<? super Unit>) continuation2);
            }

            public final Object emit(Pair<TaskRun, CapsuleRun> pair, Continuation<? super Unit> continuation2) {
                CapsuleRun capsuleRun;
                TaskState taskState;
                CapsuleRun run;
                TaskState state = null;
                TaskRun first = pair != null ? pair.getFirst() : null;
                if (first != null) {
                    PageChat.this.run = first;
                }
                if (pair == null || (capsuleRun = pair.getSecond()) == null) {
                    CardRun card = PageChat.this.getCard();
                    if (card == null || (capsuleRun = card.getRun()) == null || TaskService.INSTANCE.isActive$app_release(capsuleRun.getState())) {
                        capsuleRun = null;
                    }
                    if (capsuleRun == null) {
                        TaskRun taskRun = PageChat.this.run;
                        capsuleRun = taskRun != null ? new CapsuleRun(taskRun.getKey(), taskRun.getConversationId(), taskRun.getState().getValue(), Takeover.Stage.None, taskRun.getGoal(), PageChat.this.exchange, 0, 0, taskRun.getRunId().getValue(), false, null, 1728, null) : null;
                    }
                }
                CardRun cardRunCardRunOf = capsuleRun != null ? PageChat.this.model.cardRunOf(capsuleRun) : null;
                TaskState taskState2 = PageChat.this.lastState;
                PageChat pageChat = PageChat.this;
                if (cardRunCardRunOf != null && (run = cardRunCardRunOf.getRun()) != null) {
                    state = run.getState();
                }
                pageChat.lastState = state;
                PageChat.this.setCard(cardRunCardRunOf);
                PageChat pageChat2 = PageChat.this;
                pageChat2.setStepTags(pageChat2.tagsOf(cardRunCardRunOf));
                Boolean boolFollow = PageAskModel.INSTANCE.follow(taskState2, PageChat.this.lastState);
                if (boolFollow != null) {
                    PageChat.this.setOpen(boolFollow.booleanValue());
                }
                if (taskState2 != null && TaskService.INSTANCE.isActive$app_release(taskState2) && ((taskState = PageChat.this.lastState) == null || !TaskService.INSTANCE.isActive$app_release(taskState))) {
                    PageChat.this.loadPast(str);
                }
                PageChat.this.rebuild();
                return Unit.INSTANCE;
            }
        }, continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.browser.ui.PageChat$exchangeOf$1, reason: invalid class name */
    /* JADX INFO: compiled from: BrowserPageAsk.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<String, String> {
        AnonymousClass1(Object obj) {
            super(1, obj, PageChat.class, "appLabel", "appLabel(Ljava/lang/String;)Ljava/lang/String;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final String invoke(String p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ((PageChat) this.receiver).appLabel(p0);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.browser.ui.PageChat$exchangeOf$2, reason: invalid class name */
    /* JADX INFO: compiled from: BrowserPageAsk.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<String, String> {
        AnonymousClass2(Object obj) {
            super(1, obj, ToolLabels.class, "label", "label(Ljava/lang/String;)Ljava/lang/String;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final String invoke(String p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ((ToolLabels) this.receiver).label(p0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    public final Exchange exchangeOf(TaskRun r, TaskState s, List<RunEvent.Activity> acts) {
        Exchange exchange = this.exchange;
        if (exchange == null) {
            exchange = new Exchange(r.getGoal(), CollectionsKt.emptyList(), ExchangeStatus.Working.INSTANCE, true, null, false, null, null, null, null, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 268435440, null);
        } else {
            if (!Intrinsics.areEqual(exchange.getGoal(), r.getGoal())) {
                exchange = null;
            }
            if (exchange == null) {
                exchange = new Exchange(r.getGoal(), CollectionsKt.emptyList(), ExchangeStatus.Working.INSTANCE, true, null, false, null, null, null, null, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 268435440, null);
            }
        }
        Exchange exchange2 = exchange;
        Exchange exchangeReduce$app_release = ChatViewModel.INSTANCE.reduce$app_release(exchange2.copy((268402687 & 1) != 0 ? exchange2.goal : null, (268402687 & 2) != 0 ? exchange2.steps : null, (268402687 & 4) != 0 ? exchange2.status : null, (268402687 & 8) != 0 ? exchange2.live : false, (268402687 & 16) != 0 ? exchange2.runId : null, (268402687 & 32) != 0 ? exchange2.waitingForModel : false, (268402687 & 64) != 0 ? exchange2.draft : null, (268402687 & 128) != 0 ? exchange2.memoryNotes : null, (268402687 & 256) != 0 ? exchange2.usedMemory : null, (268402687 & 512) != 0 ? exchange2.skillNotes : null, (268402687 & 1024) != 0 ? exchange2.files : null, (268402687 & 2048) != 0 ? exchange2.audios : null, (268402687 & 4096) != 0 ? exchange2.photos : null, (268402687 & 8192) != 0 ? exchange2.startedAt : 0L, (268402687 & 16384) != 0 ? exchange2.elapsedMs : null, (32768 & 268402687) != 0 ? exchange2.activities : acts, (268402687 & 65536) != 0 ? exchange2.notes : null, (268402687 & 131072) != 0 ? exchange2.line : null, (268402687 & 262144) != 0 ? exchange2.steers : null, (268402687 & 524288) != 0 ? exchange2.keptPage : null, (268402687 & 1048576) != 0 ? exchange2.keptPageClosed : null, (268402687 & 2097152) != 0 ? exchange2.stepActions : null, (268402687 & 4194304) != 0 ? exchange2.goals : null, (268402687 & 8388608) != 0 ? exchange2.deskReply : null, (268402687 & 16777216) != 0 ? exchange2.deskTasks : null, (268402687 & 33554432) != 0 ? exchange2.deskTool : null, (268402687 & 67108864) != 0 ? exchange2.callId : null, (268402687 & 134217728) != 0 ? exchange2.atMs : null), s, new AnonymousClass1(this), new AnonymousClass2(getToolLabels()));
        this.exchange = exchangeReduce$app_release;
        return exchangeReduce$app_release;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:23:0x005e  */
    public final List<String> tagsOf(CardRun c) {
        CapsuleRun run;
        Exchange exchange;
        RunEvent.Activity activityPrevious;
        String app;
        String target;
        if (c == null || (run = c.getRun()) == null || (exchange = run.getExchange()) == null) {
            return CollectionsKt.emptyList();
        }
        CardContent cardContentContent = CapsuleCards.INSTANCE.content(c);
        CardContent.Working working = cardContentContent instanceof CardContent.Working ? (CardContent.Working) cardContentContent : null;
        if (working == null) {
            return CollectionsKt.emptyList();
        }
        List<StepRow> steps = exchange.getSteps();
        List<String> steps2 = working.getSteps();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(steps2, 10));
        int i = 0;
        for (Object obj : steps2) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            StepRow stepRow = (StepRow) CollectionsKt.getOrNull(steps, i);
            if (stepRow == null) {
                app = null;
            } else {
                List<RunEvent.Activity> activities = exchange.getActivities();
                ListIterator<RunEvent.Activity> listIterator = activities.listIterator(activities.size());
                do {
                    if (!listIterator.hasPrevious()) {
                        activityPrevious = null;
                        break;
                    }
                    activityPrevious = listIterator.previous();
                } while (activityPrevious.getStep() != stepRow.getStep());
                RunEvent.Activity activity = activityPrevious;
                String string = (activity == null || (target = activity.getTarget()) == null) ? null : StringsKt.trim((CharSequence) target).toString();
                if (string == null) {
                    string = "";
                }
                if (StringsKt.startsWith$default(string, "网站 ", false, 2, (Object) null)) {
                    app = PageAskCopy.INSTANCE.getWEB();
                } else if (ToolsKt.getPACKAGE_NAME_RE().matches(string)) {
                    app = PageAskCopy.INSTANCE.getAPP();
                } else {
                    app = null;
                }
            }
            arrayList.add(app);
            i = i2;
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadPast(String id) {
        Job job = this.loading;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.loading = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C08161(id, this.shown, null), 3, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.browser.ui.PageChat$loadPast$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BrowserPageAsk.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.browser.ui.PageChat$loadPast$1", f = "BrowserPageAsk.kt", i = {}, l = {329}, m = "invokeSuspend", n = {}, s = {})
    static final class C08161 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $id;
        final /* synthetic */ int $n;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08161(String str, int i, Continuation<? super C08161> continuation) {
            super(2, continuation);
            this.$id = str;
            this.$n = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PageChat.this.new C08161(this.$id, this.$n, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C08161) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.browser.ui.PageChat$loadPast$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: BrowserPageAsk.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0001*\u00020\u0005H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "", "Lcom/wangzan101/mika/core/agent/Turn;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.browser.ui.PageChat$loadPast$1$1", f = "BrowserPageAsk.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C01331 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends List<? extends Turn>, ? extends String>>, Object> {
            final /* synthetic */ String $id;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ PageChat this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C01331(PageChat pageChat, String str, Continuation<? super C01331> continuation) {
                super(2, continuation);
                this.this$0 = pageChat;
                this.$id = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C01331 c01331 = new C01331(this.this$0, this.$id, continuation);
                c01331.L$0 = obj;
                return c01331;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends List<? extends Turn>, ? extends String>> continuation) {
                return invoke2(coroutineScope, (Continuation<? super Pair<? extends List<Turn>, String>>) continuation);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<? extends List<Turn>, String>> continuation) {
                return ((C01331) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM9749constructorimpl;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                PageChat pageChat = this.this$0;
                String str = this.$id;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(TuplesKt.to(pageChat.store.turns(str), pageChat.store.title(str)));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
                return Result.m9755isFailureimpl(objM9749constructorimpl) ? TuplesKt.to(CollectionsKt.emptyList(), null) : objM9749constructorimpl;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = BuildersKt.withContext(Dispatchers.getIO(), new C01331(PageChat.this, this.$id, null), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Pair pair = (Pair) obj;
            List list = (List) pair.component1();
            String str = (String) pair.component2();
            if (!Intrinsics.areEqual(PageChat.this.getConversationId(), this.$id)) {
                return Unit.INSTANCE;
            }
            if (str != null && PageChat.this.getTitle() == null) {
                PageChat.this.setTitle(str);
            }
            PageChat pageChat = PageChat.this;
            List listTakeLast = CollectionsKt.takeLast(list, RangesKt.coerceAtLeast(this.$n, list.size()));
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTakeLast, 10));
            Iterator it = listTakeLast.iterator();
            while (it.hasNext()) {
                arrayList.add(new PastTurn((Turn) it.next(), null, 2, null));
            }
            pageChat.past = arrayList;
            PageChat.this.rebuild();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void rebuild() {
        List<PastTurn> list;
        String conversationId = getConversationId();
        if (conversationId == null || (list = this.past) == null) {
            return;
        }
        List<CardRun> listListOfNotNull = CollectionsKt.listOfNotNull(getCard());
        CapsuleThreads capsuleThreads = CapsuleThreads.INSTANCE;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            String runId = ((PastTurn) it.next()).getTurn().getRunId();
            if (runId != null) {
                arrayList.add(runId);
            }
        }
        setThread(CapsuleThreads.INSTANCE.build(list, this.shown, capsuleThreads.liveTail(listListOfNotNull, conversationId, CollectionsKt.toSet(arrayList)), this.app.getTaskState().getSummarizing().getValue(), new Function1() { // from class: com.wangzan101.mika.browser.ui.PageChat$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PageChat.rebuild$lambda$16(this.f$0, (CardRun) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List rebuild$lambda$16(PageChat pageChat, CardRun r) {
        Intrinsics.checkNotNullParameter(r, "r");
        CapsuleThreads capsuleThreads = CapsuleThreads.INSTANCE;
        Exchange exchange = r.getRun().getExchange();
        List<RunEvent.Activity> activities = exchange != null ? exchange.getActivities() : null;
        if (activities == null) {
            activities = CollectionsKt.emptyList();
        }
        return capsuleThreads.places(activities, new PageChat$rebuild$1$1(pageChat));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String appLabel(String pkg) {
        HashMap<String, String> map = this.appLabels;
        String strAppLabel = map.get(pkg);
        if (strAppLabel == null) {
            strAppLabel = ConfirmationNotifier.INSTANCE.appLabel(this.context, pkg);
            map.put(pkg, strAppLabel);
        }
        return strAppLabel;
    }

    public final CardActions getActions() {
        return this.actions;
    }

    public final void show$app_release(String id, CardRun card, ChatThread thread) {
        CapsuleRun run;
        CapsuleRun run2;
        Job job = this.watching;
        TaskState state = null;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.watching = null;
        setConversationId(id);
        setCard(card);
        setThread(thread);
        Boolean boolFollow = PageAskModel.INSTANCE.follow(this.lastState, (card == null || (run2 = card.getRun()) == null) ? null : run2.getState());
        if (boolFollow != null) {
            setOpen(boolFollow.booleanValue());
        }
        if (card != null && (run = card.getRun()) != null) {
            state = run.getState();
        }
        this.lastState = state;
    }

    public final void handBack() {
        TaskRun taskRun = this.run;
        if (taskRun == null) {
            return;
        }
        TaskService.Companion companion = TaskService.INSTANCE;
        Context context = this.context;
        Takeover takeover = taskRun.getTakeover();
        companion.handBack(context, takeover != null ? Integer.valueOf(takeover.getWaitKey()) : null, taskRun.getKey());
    }

    public final void touched() {
        this.browser.userTouched();
    }

    /* JADX INFO: compiled from: BrowserPageAsk.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/browser/ui/PageChat$Companion;", "", "<init>", "()V", "TAG", "", "SITE_PREFIX", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
