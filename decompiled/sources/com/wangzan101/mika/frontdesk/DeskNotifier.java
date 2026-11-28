package com.wangzan101.mika.frontdesk;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.R;
import com.wangzan101.mika.chat.ConversationStore;
import com.wangzan101.mika.core.agent.Turn;
import com.wangzan101.mika.core.frontdesk.ActionKind;
import com.wangzan101.mika.core.frontdesk.DeskEvent;
import com.wangzan101.mika.core.frontdesk.DeskReport;
import com.wangzan101.mika.core.frontdesk.DeskSink;
import com.wangzan101.mika.core.frontdesk.ReportPolicy;
import com.wangzan101.mika.core.general.HistoryRead;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.ui.MarkdownModel;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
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
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: DeskNotifier.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0096@¢\u0006\u0002\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/frontdesk/DeskNotifier;", "Lcom/wangzan101/mika/core/frontdesk/DeskSink;", "conversations", "Lcom/wangzan101/mika/chat/ConversationStore;", "notify", "Lkotlin/Function1;", "Lcom/wangzan101/mika/frontdesk/DeskNotice;", "", "<init>", "(Lcom/wangzan101/mika/chat/ConversationStore;Lkotlin/jvm/functions/Function1;)V", "record", TerminalActivity.EXTRA_CONVERSATION, "", "report", "Lcom/wangzan101/mika/core/frontdesk/DeskReport;", "(Ljava/lang/String;Lcom/wangzan101/mika/core/frontdesk/DeskReport;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeskNotifier implements DeskSink {
    public static final String STATUS = "desk_report";
    private static final String TAG = "MikaDesk";
    private final ConversationStore conversations;
    private final Function1<DeskNotice, Unit> notify;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.wangzan101.mika.frontdesk.DeskNotifier$record$1, reason: invalid class name */
    /* JADX INFO: compiled from: DeskNotifier.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.frontdesk.DeskNotifier", f = "DeskNotifier.kt", i = {0, 0, 0, 0}, l = {45}, m = "record", n = {TerminalActivity.EXTRA_CONVERSATION, "report", NotificationCompat.CATEGORY_EVENT, "line"}, s = {"L$0", "L$1", "L$2", "L$3"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DeskNotifier.this.record(null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DeskNotifier(ConversationStore conversations, Function1<? super DeskNotice, Unit> notify) {
        Intrinsics.checkNotNullParameter(conversations, "conversations");
        Intrinsics.checkNotNullParameter(notify, "notify");
        this.conversations = conversations;
        this.notify = notify;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x008f  */
    /* JADX WARN: Code duplicated, block: B:29:0x0092  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.frontdesk.DeskSink
    public Object record(String str, DeskReport deskReport, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        DeskEvent event;
        String strLine;
        String str2;
        DeskReport deskReport2;
        DeskEvent deskEvent;
        String str3;
        String plainText;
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        boolean z = true;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            event = deskReport.getEvent();
            if (event instanceof DeskEvent.Queued) {
                return Unit.INSTANCE;
            }
            Companion companion = INSTANCE;
            strLine = companion.line(event);
            String strRowText = companion.rowText(deskReport);
            if (strRowText != null) {
                CoroutineDispatcher io2 = Dispatchers.getIO();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(str, strRowText, event, null);
                anonymousClass1.L$0 = str;
                anonymousClass1.L$1 = deskReport;
                anonymousClass1.L$2 = event;
                anonymousClass1.L$3 = strLine;
                anonymousClass1.label = 1;
                if (BuildersKt.withContext(io2, anonymousClass2, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str2 = str;
                deskReport2 = deskReport;
                deskEvent = event;
                str3 = strLine;
            }
            if (!ReportPolicy.INSTANCE.notifies(event)) {
                return Unit.INSTANCE;
            }
            if (!(event instanceof DeskEvent.NeedsAnswer) && !(event instanceof DeskEvent.NeedsAction)) {
                z = false;
            }
            plainText = MarkdownModel.INSTANCE.toPlainText(strLine);
            if (!StringsKt.isBlank(plainText)) {
                strLine = plainText;
            }
            this.notify.invoke(new DeskNotice(str, deskReport.getTitle(), strLine, z));
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        str3 = (String) anonymousClass1.L$3;
        deskEvent = (DeskEvent) anonymousClass1.L$2;
        deskReport2 = (DeskReport) anonymousClass1.L$1;
        str2 = (String) anonymousClass1.L$0;
        ResultKt.throwOnFailure(obj);
        strLine = str3;
        event = deskEvent;
        str = str2;
        deskReport = deskReport2;
        if (!ReportPolicy.INSTANCE.notifies(event)) {
            return Unit.INSTANCE;
        }
        if (!(event instanceof DeskEvent.NeedsAnswer)) {
            z = false;
        }
        plainText = MarkdownModel.INSTANCE.toPlainText(strLine);
        if (!StringsKt.isBlank(plainText)) {
            strLine = plainText;
        }
        this.notify.invoke(new DeskNotice(str, deskReport.getTitle(), strLine, z));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.frontdesk.DeskNotifier$record$2, reason: invalid class name */
    /* JADX INFO: compiled from: DeskNotifier.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.frontdesk.DeskNotifier$record$2", f = "DeskNotifier.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $conversationId;
        final /* synthetic */ DeskEvent $event;
        final /* synthetic */ String $outcome;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, String str2, DeskEvent deskEvent, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$conversationId = str;
            this.$outcome = str2;
            this.$event = deskEvent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DeskNotifier.this.new AnonymousClass2(this.$conversationId, this.$outcome, this.$event, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ConversationStore.append$default(DeskNotifier.this.conversations, this.$conversationId, new Turn("", this.$outcome, "desk_report", null, "desk:" + UUID.randomUUID(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, CollectionsKt.listOf(this.$event.getTaskId()), null, 12582888, null), null, 4, null);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: compiled from: DeskNotifier.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fJ\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/frontdesk/DeskNotifier$Companion;", "", "<init>", "()V", "STATUS", "", "TAG", "rowText", "report", "Lcom/wangzan101/mika/core/frontdesk/DeskReport;", "line", NotificationCompat.CATEGORY_EVENT, "Lcom/wangzan101/mika/core/frontdesk/DeskEvent;", "post", "", "context", "Landroid/content/Context;", HistoryRead.NOTICE, "Lcom/wangzan101/mika/frontdesk/DeskNotice;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: DeskNotifier.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ActionKind.values().length];
                try {
                    iArr[ActionKind.Confirm.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ActionKind.Takeover.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ActionKind.Prerequisite.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String rowText(DeskReport report) {
            Intrinsics.checkNotNullParameter(report, "report");
            DeskEvent event = report.getEvent();
            if (event instanceof DeskEvent.Succeeded) {
                String string = StringsKt.trim((CharSequence) ((DeskEvent.Succeeded) event).getAnswer()).toString();
                if (StringsKt.isBlank(string)) {
                    string = UiTextKt.tr(R.string.desk_report_line, report.getTitle(), DeskNotifier.INSTANCE.line(event));
                }
                return string;
            }
            if ((event instanceof DeskEvent.Failed) || (event instanceof DeskEvent.Cancelled)) {
                return UiTextKt.tr(R.string.desk_report_line, report.getTitle(), line(event));
            }
            return null;
        }

        public final String line(DeskEvent event) {
            int i;
            Intrinsics.checkNotNullParameter(event, "event");
            if (event instanceof DeskEvent.Started) {
                return UiTextKt.tr(R.string.desk_report_started, new Object[0]);
            }
            if (event instanceof DeskEvent.Queued) {
                return UiTextKt.trPlural(R.plurals.queue_ahead, ((DeskEvent.Queued) event).getPosition(), new Object[0]);
            }
            if (event instanceof DeskEvent.Progress) {
                return ((DeskEvent.Progress) event).getLine();
            }
            if (event instanceof DeskEvent.NeedsAnswer) {
                return UiTextKt.tr(R.string.desk_report_needs_answer, ((DeskEvent.NeedsAnswer) event).getPrompt());
            }
            if (event instanceof DeskEvent.NeedsAction) {
                int i2 = WhenMappings.$EnumSwitchMapping$0[((DeskEvent.NeedsAction) event).getKind().ordinal()];
                if (i2 == 1) {
                    i = R.string.desk_report_needs_confirm;
                } else if (i2 == 2) {
                    i = R.string.desk_report_needs_takeover;
                } else {
                    if (i2 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i = R.string.desk_report_needs_prerequisite;
                }
                return UiTextKt.tr(i, new Object[0]);
            }
            if (event instanceof DeskEvent.Succeeded) {
                return UiTextKt.tr(R.string.desk_report_succeeded, ((DeskEvent.Succeeded) event).getAnswer());
            }
            if (event instanceof DeskEvent.Failed) {
                return UiTextKt.tr(R.string.desk_report_failed, ((DeskEvent.Failed) event).getReason());
            }
            if (event instanceof DeskEvent.Cancelled) {
                return UiTextKt.tr(R.string.desk_report_cancelled, new Object[0]);
            }
            throw new NoWhenBranchMatchedException();
        }

        public final void post(Context context, DeskNotice notice) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(notice, "notice");
            try {
                TaskService.INSTANCE.ensureChannels$app_release(context);
                ((NotificationManager) context.getSystemService(NotificationManager.class)).notify(TaskService.INSTANCE.nextResultId$app_release(), new Notification.Builder(context, notice.getNeedsYou() ? TaskService.CHANNEL_ATTENTION : TaskService.CHANNEL_RESULT).setSmallIcon(R.drawable.ic_notification).setContentTitle(notice.getTitle()).setContentText(notice.getText()).setStyle(new Notification.BigTextStyle().bigText(notice.getText())).setContentIntent(TaskService.INSTANCE.openApp$app_release(context, notice.getConversationId())).setAutoCancel(true).build());
            } catch (Exception e) {
                Log.w(DeskNotifier.TAG, "could not post desk notice", e);
            }
        }
    }
}
