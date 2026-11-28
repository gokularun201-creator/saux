package com.wangzan101.mika.capsule;

import android.content.Context;
import android.util.Log;
import android.widget.Toast;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.MikaApp;
import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.phone.a11y.OverlayWindow;
import com.wangzan101.mika.chat.ConversationStore;
import com.wangzan101.mika.chat.UserScreenFiles;
import com.wangzan101.mika.chat.ui.FollowUpMode;
import com.wangzan101.mika.chat.ui.ScreenCopy;
import com.wangzan101.mika.core.device.access.AppAccessState;
import com.wangzan101.mika.core.screen.user.CapturedScreen;
import com.wangzan101.mika.core.screen.user.UserScreen;
import com.wangzan101.mika.core.screen.user.UserScreenMessage;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.task.ConfirmationNotifier;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: CapsuleInputOps.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0003\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0004\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\u0014\u0010\u0005\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0000\u001a\f\u0010\b\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a8\u0010\t\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u0012H\u0000\u001a6\u0010\u0013\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u0012H\u0000\u001a\f\u0010\u0017\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0018\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\u0014\u0010\u0019\u001a\u0004\u0018\u00010\u0015*\u00020\u0002H\u0080@¢\u0006\u0002\u0010\u001a\u001a\u001c\u0010\u001b\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0000¨\u0006\u001c"}, d2 = {"openInput", "", "Lcom/wangzan101/mika/capsule/CapsuleController;", "closeInput", "back", "zoom", "on", "", "send", "submit", "c", "Lcom/wangzan101/mika/capsule/CardView;", "kind", "Lcom/wangzan101/mika/capsule/CardInputKind;", "text", "", TerminalActivity.EXTRA_CONVERSATION, "mode", "Lcom/wangzan101/mika/chat/ui/FollowUpMode;", "deliver", "shot", "Lcom/wangzan101/mika/core/screen/user/CapturedScreen;", "words", "previewScreen", "captureForCard", "captureScreen", "(Lcom/wangzan101/mika/capsule/CapsuleController;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startIn", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CapsuleInputOpsKt {

    /* JADX INFO: compiled from: CapsuleInputOps.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CardInputKind.values().length];
            try {
                iArr[CardInputKind.Steer.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CardInputKind.Answer.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CardInputKind.Continue.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CardInputKind.Start.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.capsule.CapsuleInputOpsKt$captureScreen$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CapsuleInputOps.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.capsule.CapsuleInputOpsKt", f = "CapsuleInputOps.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3}, l = {176, 184, 186, 198}, m = "captureScreen", n = {"$this$captureScreen", NotificationCompat.CATEGORY_SERVICE, "w", "c", "$this$captureScreen", NotificationCompat.CATEGORY_SERVICE, "w", "c", "store", "sources", "$this$captureScreen", NotificationCompat.CATEGORY_SERVICE, "store", "sources", "$this$captureScreen", NotificationCompat.CATEGORY_SERVICE, "store", "sources"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3"})
    static final class C11721 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        C11721(Continuation<? super C11721> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CapsuleInputOpsKt.captureScreen(null, this);
        }
    }

    public static final void openInput(CapsuleController capsuleController) {
        Intrinsics.checkNotNullParameter(capsuleController, "<this>");
        if (capsuleController.getInputUi$app_release().getOpen()) {
            return;
        }
        OverlayWindow cardWindow = capsuleController.getCardWindow();
        if (cardWindow != null) {
            cardWindow.setFocusable(true);
        }
        capsuleController.setInputUi$app_release(CardInputUi.copy$default(capsuleController.getInputUi$app_release(), true, null, null, null, 14, null));
    }

    public static final void closeInput(CapsuleController capsuleController) {
        Intrinsics.checkNotNullParameter(capsuleController, "<this>");
        if (capsuleController.getInputUi$app_release().getOpen()) {
            capsuleController.setInputUi$app_release(CardInputUi.copy$default(capsuleController.getInputUi$app_release(), false, null, null, null, 14, null));
            OverlayWindow cardWindow = capsuleController.getCardWindow();
            if (cardWindow != null) {
                cardWindow.setFocusable(false);
            }
        }
    }

    public static final void back(CapsuleController capsuleController) {
        Intrinsics.checkNotNullParameter(capsuleController, "<this>");
        if (capsuleController.getInputUi$app_release().getOpen()) {
            closeInput(capsuleController);
        } else if (capsuleController.getZoomed$app_release()) {
            zoom(capsuleController, false);
        } else if (capsuleController.getExpanded()) {
            CapsuleGesturesKt.collapse(capsuleController);
        }
    }

    public static final void zoom(CapsuleController capsuleController, boolean z) {
        Intrinsics.checkNotNullParameter(capsuleController, "<this>");
        capsuleController.setZoomed$app_release(z);
        CapsuleLayoutKt.applyDrag(capsuleController);
    }

    public static final void send(CapsuleController capsuleController) {
        CardInput cardInputInput;
        CardInputKind kind;
        Intrinsics.checkNotNullParameter(capsuleController, "<this>");
        Context applicationContext = capsuleController.getContext().getApplicationContext();
        MikaApp mikaApp = applicationContext instanceof MikaApp ? (MikaApp) applicationContext : null;
        if (mikaApp != null && mikaApp.getTeachReady() && mikaApp.getTeach().blocksTasks()) {
            Toast.makeText(capsuleController.getContext(), UiTextKt.tr(R.string.teach_blocked_task, new Object[0]), 1).show();
            return;
        }
        String string = StringsKt.trim((CharSequence) capsuleController.getInputUi$app_release().getDraft()).toString();
        PendingScreen screen = capsuleController.getInputUi$app_release().getScreen();
        CapturedScreen shot = screen != null ? screen.getShot() : null;
        CardView card$app_release = capsuleController.getCard$app_release();
        if (card$app_release == null || (cardInputInput = CapsuleCards.INSTANCE.input(card$app_release)) == null || (kind = cardInputInput.getKind()) == null) {
            return;
        }
        if (string.length() == 0 && shot == null) {
            return;
        }
        FollowUpMode followUpMode = capsuleController.getInputUi$app_release().getFollowUpMode();
        capsuleController.setInputUi$app_release(new CardInputUi(false, null, null, null, 15, null));
        OverlayWindow cardWindow = capsuleController.getCardWindow();
        if (cardWindow != null) {
            cardWindow.setFocusable(false);
        }
        if (shot != null) {
            deliver(capsuleController, card$app_release, kind, shot, string, followUpMode);
        } else {
            submit(capsuleController, card$app_release, kind, string, CapsuleCards.INSTANCE.conversationOf(card$app_release), followUpMode);
        }
        CapsuleRenderKt.refresh(capsuleController);
    }

    public static /* synthetic */ void submit$default(CapsuleController capsuleController, CardView cardView, CardInputKind cardInputKind, String str, String str2, FollowUpMode followUpMode, int i, Object obj) {
        if ((i & 16) != 0) {
            followUpMode = FollowUpMode.Steer;
        }
        submit(capsuleController, cardView, cardInputKind, str, str2, followUpMode);
    }

    public static final void submit(CapsuleController capsuleController, CardView c, CardInputKind kind, String text, String str, FollowUpMode mode) {
        CapsuleRun run;
        Intrinsics.checkNotNullParameter(capsuleController, "<this>");
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(mode, "mode");
        if (c instanceof CardView.Detail) {
            run = ((CardView.Detail) c).getRun().getRun();
        } else {
            if (c instanceof CardView.Chat) {
                CardRun run2 = ((CardView.Chat) c).getRun();
                if (run2 != null) {
                    run = run2.getRun();
                }
            } else if (!(c instanceof CardView.Kept)) {
                throw new NoWhenBranchMatchedException();
            }
            run = null;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[kind.ordinal()];
        if (i == 1) {
            if (run != null) {
                if (mode == FollowUpMode.Queue) {
                    TaskService.Companion companion = TaskService.INSTANCE;
                    Context context = capsuleController.getContext();
                    String conversationId = run.getConversationId();
                    String string = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    TaskService.Companion.enqueueFollowUp$default(companion, context, conversationId, string, text, null, false, 48, null);
                    return;
                }
                TaskService.INSTANCE.start(capsuleController.getContext(), text, (16 & 4) != 0 ? null : run.getConversationId(), (16 & 8) != 0 ? null : UUID.randomUUID().toString(), (16 & 16) != 0 ? null : null);
                return;
            }
            return;
        }
        if (i == 2) {
            if (run != null) {
                TaskService.INSTANCE.answer(capsuleController.getContext(), text, run.getKey());
            }
        } else if (i != 3) {
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            startIn(capsuleController, str == null ? ConversationStore.INSTANCE.shared(capsuleController.getContext()).newConversation() : str, text);
        } else if (run != null) {
            startIn(capsuleController, run.getConversationId(), text);
        }
    }

    public static /* synthetic */ void deliver$default(CapsuleController capsuleController, CardView cardView, CardInputKind cardInputKind, CapturedScreen capturedScreen, String str, FollowUpMode followUpMode, int i, Object obj) {
        if ((i & 16) != 0) {
            followUpMode = FollowUpMode.Steer;
        }
        deliver(capsuleController, cardView, cardInputKind, capturedScreen, str, followUpMode);
    }

    public static final void deliver(CapsuleController capsuleController, CardView c, CardInputKind kind, CapturedScreen shot, String words, FollowUpMode mode) {
        Intrinsics.checkNotNullParameter(capsuleController, "<this>");
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(shot, "shot");
        Intrinsics.checkNotNullParameter(words, "words");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Context applicationContext = capsuleController.getContext().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
        AppAccessState appAccessStateCurrent = ((MikaApp) applicationContext).getAppAccess().current();
        if (!shot.getSourcePackages().isEmpty()) {
            Set<String> sourcePackages = shot.getSourcePackages();
            if (!(sourcePackages instanceof Collection) || !sourcePackages.isEmpty()) {
                Iterator<T> it = sourcePackages.iterator();
                while (it.hasNext()) {
                    if (!appAccessStateCurrent.canShare((String) it.next())) {
                    }
                }
            }
            String strConversationOf = CapsuleCards.INSTANCE.conversationOf(c);
            if (strConversationOf == null) {
                strConversationOf = ConversationStore.INSTANCE.shared(capsuleController.getContext()).newConversation();
            }
            BuildersKt__Builders_commonKt.launch$default(capsuleController.getScope(), null, null, new C11732(capsuleController, shot, c, kind, words, strConversationOf, mode, null), 3, null);
            return;
        }
        capsuleController.setInputUi$app_release(CardInputUi.copy$default(capsuleController.getInputUi$app_release(), false, null, null, null, 11, null));
        Toast.makeText(capsuleController.getContext(), UiTextKt.tr(R.string.appaccess_share_expired, new Object[0]), 0).show();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.capsule.CapsuleInputOpsKt$deliver$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CapsuleInputOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.capsule.CapsuleInputOpsKt$deliver$2", f = "CapsuleInputOps.kt", i = {}, l = {116}, m = "invokeSuspend", n = {}, s = {})
    static final class C11732 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CardView $c;
        final /* synthetic */ String $conversationId;
        final /* synthetic */ CardInputKind $kind;
        final /* synthetic */ FollowUpMode $mode;
        final /* synthetic */ CapturedScreen $shot;
        final /* synthetic */ CapsuleController $this_deliver;
        final /* synthetic */ String $words;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11732(CapsuleController capsuleController, CapturedScreen capturedScreen, CardView cardView, CardInputKind cardInputKind, String str, String str2, FollowUpMode followUpMode, Continuation<? super C11732> continuation) {
            super(2, continuation);
            this.$this_deliver = capsuleController;
            this.$shot = capturedScreen;
            this.$c = cardView;
            this.$kind = cardInputKind;
            this.$words = str;
            this.$conversationId = str2;
            this.$mode = followUpMode;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C11732 c11732 = new C11732(this.$this_deliver, this.$shot, this.$c, this.$kind, this.$words, this.$conversationId, this.$mode, continuation);
            c11732.L$0 = obj;
            return c11732;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11732) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM9749constructorimpl;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    CapsuleController capsuleController = this.$this_deliver;
                    String str = this.$conversationId;
                    CapturedScreen capturedScreen = this.$shot;
                    Result.Companion companion = Result.INSTANCE;
                    Context applicationContext = capsuleController.getContext().getApplicationContext();
                    Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
                    UserScreenFiles userScreens = ((MikaApp) applicationContext).getUserScreens();
                    this.label = 1;
                    obj = userScreens.save(str, capturedScreen, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                objM9749constructorimpl = Result.m9749constructorimpl((UserScreen) obj);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
            if (thM9752exceptionOrNullimpl != null) {
                Log.w(CapsuleController.TAG, "could not save the screen", thM9752exceptionOrNullimpl);
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = null;
            }
            UserScreen userScreen = (UserScreen) objM9749constructorimpl;
            if (userScreen == null) {
                return Unit.INSTANCE;
            }
            Context applicationContext2 = this.$this_deliver.getContext().getApplicationContext();
            Intrinsics.checkNotNull(applicationContext2, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
            AppAccessState appAccessStateCurrent = ((MikaApp) applicationContext2).getAppAccess().current();
            Set<String> sourcePackages = this.$shot.getSourcePackages();
            if (!(sourcePackages instanceof Collection) || !sourcePackages.isEmpty()) {
                Iterator<T> it = sourcePackages.iterator();
                while (it.hasNext()) {
                    if (!appAccessStateCurrent.canShare((String) it.next())) {
                        CapsuleController capsuleController2 = this.$this_deliver;
                        capsuleController2.setInputUi$app_release(CardInputUi.copy$default(capsuleController2.getInputUi$app_release(), false, null, null, null, 11, null));
                        Toast.makeText(this.$this_deliver.getContext(), UiTextKt.tr(R.string.appaccess_share_expired, new Object[0]), 0).show();
                        return Unit.INSTANCE;
                    }
                }
            }
            CapsuleInputOpsKt.submit(this.$this_deliver, this.$c, this.$kind, UserScreenMessage.INSTANCE.compose(userScreen.getId(), this.$words), this.$conversationId, this.$mode);
            CapsuleRenderKt.refresh(this.$this_deliver);
            return Unit.INSTANCE;
        }
    }

    public static final void previewScreen(CapsuleController capsuleController) {
        Intrinsics.checkNotNullParameter(capsuleController, "<this>");
        CapsuleView.Shown view$app_release = capsuleController.getView$app_release();
        if (view$app_release == null || capsuleController.getCapturing()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(capsuleController.getScope(), null, null, new C11741(view$app_release, capsuleController, null), 3, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.capsule.CapsuleInputOpsKt$previewScreen$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CapsuleInputOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.capsule.CapsuleInputOpsKt$previewScreen$1", f = "CapsuleInputOps.kt", i = {2}, l = {138, TarConstants.CHKSUM_OFFSET, 149}, m = "invokeSuspend", n = {"shot"}, s = {"L$0"})
    static final class C11741 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CapsuleController $this_previewScreen;
        final /* synthetic */ CapsuleView.Shown $v;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11741(CapsuleView.Shown shown, CapsuleController capsuleController, Continuation<? super C11741> continuation) {
            super(2, continuation);
            this.$v = shown;
            this.$this_previewScreen = capsuleController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11741(this.$v, this.$this_previewScreen, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11741) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:25:0x008b  */
        /* JADX WARN: Code duplicated, block: B:37:0x00bc  */
        /* JADX WARN: Code duplicated, block: B:39:0x00bf  */
        /* JADX WARN: Code duplicated, block: B:41:0x00d9 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:42:0x00da  */
        /* JADX WARN: Code duplicated, block: B:45:0x00e6  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            CapsuleController capsuleController;
            CardView cardViewOf$default;
            CardInputKind kind;
            CardInput cardInputInput;
            CapturedScreen capturedScreen;
            Object objWithContext;
            CapturedScreen capturedScreen2;
            ImageBitmap imageBitmap;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    capsuleController = (CapsuleController) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    capturedScreen = (CapturedScreen) obj;
                    if (capturedScreen == null) {
                        return Unit.INSTANCE;
                    }
                    this.L$0 = capturedScreen;
                    this.label = 3;
                    objWithContext = BuildersKt.withContext(Dispatchers.getDefault(), new CapsuleInputOpsKt$previewScreen$1$thumb$1(capturedScreen, null), this);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    capturedScreen2 = capturedScreen;
                    obj = objWithContext;
                } else {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    capturedScreen2 = (CapturedScreen) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                imageBitmap = (ImageBitmap) obj;
                if (this.$this_previewScreen.getExpanded()) {
                    CapsuleController capsuleController2 = this.$this_previewScreen;
                    capsuleController2.setInputUi$app_release(CardInputUi.copy$default(capsuleController2.getInputUi$app_release(), false, null, new PendingScreen(capturedScreen2, imageBitmap), null, 11, null));
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            if (this.$v.getKind() == CapsuleKind.Idle || this.$v.getKind() == CapsuleKind.Notice) {
                capsuleController = this.$this_previewScreen;
                this.L$0 = capsuleController;
                this.label = 1;
                obj = CapsuleThreadOpsKt.loadIdle(capsuleController, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            cardViewOf$default = CapsuleCards.of$default(CapsuleCards.INSTANCE, this.$this_previewScreen.getModel().cardRuns(), this.$this_previewScreen.getFollow(), this.$this_previewScreen.getIdle(), null, 8, null);
            if (cardViewOf$default != null || (cardInputInput = CapsuleCards.INSTANCE.input(cardViewOf$default)) == null) {
                kind = null;
            } else {
                kind = cardInputInput.getKind();
            }
            if (cardViewOf$default != null || kind == null) {
                CapsuleGesturesKt.expand(this.$this_previewScreen);
                return Unit.INSTANCE;
            }
            String strConversationOf = CapsuleCards.INSTANCE.conversationOf(cardViewOf$default);
            if (strConversationOf != null) {
                this.$this_previewScreen.setFollow$app_release(strConversationOf);
            }
            CapsuleGesturesKt.open(this.$this_previewScreen);
            CapsuleRenderKt.refresh(this.$this_previewScreen);
            this.L$0 = null;
            this.label = 2;
            obj = CapsuleInputOpsKt.captureScreen(this.$this_previewScreen, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            capturedScreen = (CapturedScreen) obj;
            if (capturedScreen == null) {
                return Unit.INSTANCE;
            }
            this.L$0 = capturedScreen;
            this.label = 3;
            objWithContext = BuildersKt.withContext(Dispatchers.getDefault(), new CapsuleInputOpsKt$previewScreen$1$thumb$1(capturedScreen, null), this);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
            capturedScreen2 = capturedScreen;
            obj = objWithContext;
            imageBitmap = (ImageBitmap) obj;
            if (this.$this_previewScreen.getExpanded()) {
                CapsuleController capsuleController3 = this.$this_previewScreen;
                capsuleController3.setInputUi$app_release(CardInputUi.copy$default(capsuleController3.getInputUi$app_release(), false, null, new PendingScreen(capturedScreen2, imageBitmap), null, 11, null));
            }
            return Unit.INSTANCE;
            capsuleController.setIdle$app_release((CardView.Chat) obj);
            cardViewOf$default = CapsuleCards.of$default(CapsuleCards.INSTANCE, this.$this_previewScreen.getModel().cardRuns(), this.$this_previewScreen.getFollow(), this.$this_previewScreen.getIdle(), null, 8, null);
            if (cardViewOf$default != null) {
                kind = null;
            } else {
                kind = null;
            }
            if (cardViewOf$default != null) {
            }
            CapsuleGesturesKt.expand(this.$this_previewScreen);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.capsule.CapsuleInputOpsKt$captureForCard$1, reason: invalid class name */
    /* JADX INFO: compiled from: CapsuleInputOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.capsule.CapsuleInputOpsKt$captureForCard$1", f = "CapsuleInputOps.kt", i = {1}, l = {158, 159}, m = "invokeSuspend", n = {"shot"}, s = {"L$0"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CapsuleController $this_captureForCard;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(CapsuleController capsuleController, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$this_captureForCard = capsuleController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$this_captureForCard, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0062  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            CapturedScreen capturedScreen;
            ImageBitmap imageBitmap;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    capturedScreen = (CapturedScreen) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                imageBitmap = (ImageBitmap) obj;
                if (this.$this_captureForCard.getExpanded()) {
                    CapsuleController capsuleController = this.$this_captureForCard;
                    capsuleController.setInputUi$app_release(CardInputUi.copy$default(capsuleController.getInputUi$app_release(), false, null, new PendingScreen(capturedScreen, imageBitmap), null, 11, null));
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = CapsuleInputOpsKt.captureScreen(this.$this_captureForCard, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            CapturedScreen capturedScreen2 = (CapturedScreen) obj;
            if (capturedScreen2 == null) {
                return Unit.INSTANCE;
            }
            this.L$0 = capturedScreen2;
            this.label = 2;
            Object objWithContext = BuildersKt.withContext(Dispatchers.getDefault(), new CapsuleInputOpsKt$captureForCard$1$thumb$1(capturedScreen2, null), this);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
            capturedScreen = capturedScreen2;
            obj = objWithContext;
            imageBitmap = (ImageBitmap) obj;
            if (this.$this_captureForCard.getExpanded()) {
                CapsuleController capsuleController2 = this.$this_captureForCard;
                capsuleController2.setInputUi$app_release(CardInputUi.copy$default(capsuleController2.getInputUi$app_release(), false, null, new PendingScreen(capturedScreen, imageBitmap), null, 11, null));
            }
            return Unit.INSTANCE;
        }
    }

    public static final void captureForCard(CapsuleController capsuleController) {
        Intrinsics.checkNotNullParameter(capsuleController, "<this>");
        if (capsuleController.getCapturing()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(capsuleController.getScope(), null, null, new AnonymousClass1(capsuleController, null), 3, null);
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0252 A[Catch: all -> 0x0187, TryCatch #2 {all -> 0x0187, blocks: (B:102:0x023f, B:104:0x0248, B:113:0x026d, B:117:0x027d, B:119:0x0281, B:122:0x0287, B:125:0x028e, B:107:0x0252, B:108:0x0256, B:110:0x025c, B:81:0x01b6, B:85:0x01be, B:87:0x01d8, B:89:0x01df, B:98:0x0205, B:92:0x01e9, B:93:0x01ed, B:95:0x01f3, B:130:0x02a3, B:132:0x02a7, B:135:0x02ad, B:137:0x02b3, B:69:0x0177, B:61:0x0140, B:63:0x0146, B:65:0x0156, B:77:0x018a, B:51:0x00f8, B:55:0x0117, B:57:0x0125, B:60:0x0131, B:46:0x00d1, B:48:0x00db), top: B:148:0x00d1 }] */
    /* JADX WARN: Code duplicated, block: B:110:0x025c A[Catch: all -> 0x0187, TryCatch #2 {all -> 0x0187, blocks: (B:102:0x023f, B:104:0x0248, B:113:0x026d, B:117:0x027d, B:119:0x0281, B:122:0x0287, B:125:0x028e, B:107:0x0252, B:108:0x0256, B:110:0x025c, B:81:0x01b6, B:85:0x01be, B:87:0x01d8, B:89:0x01df, B:98:0x0205, B:92:0x01e9, B:93:0x01ed, B:95:0x01f3, B:130:0x02a3, B:132:0x02a7, B:135:0x02ad, B:137:0x02b3, B:69:0x0177, B:61:0x0140, B:63:0x0146, B:65:0x0156, B:77:0x018a, B:51:0x00f8, B:55:0x0117, B:57:0x0125, B:60:0x0131, B:46:0x00d1, B:48:0x00db), top: B:148:0x00d1 }] */
    /* JADX WARN: Code duplicated, block: B:117:0x027d A[Catch: all -> 0x0187, TRY_ENTER, TryCatch #2 {all -> 0x0187, blocks: (B:102:0x023f, B:104:0x0248, B:113:0x026d, B:117:0x027d, B:119:0x0281, B:122:0x0287, B:125:0x028e, B:107:0x0252, B:108:0x0256, B:110:0x025c, B:81:0x01b6, B:85:0x01be, B:87:0x01d8, B:89:0x01df, B:98:0x0205, B:92:0x01e9, B:93:0x01ed, B:95:0x01f3, B:130:0x02a3, B:132:0x02a7, B:135:0x02ad, B:137:0x02b3, B:69:0x0177, B:61:0x0140, B:63:0x0146, B:65:0x0156, B:77:0x018a, B:51:0x00f8, B:55:0x0117, B:57:0x0125, B:60:0x0131, B:46:0x00d1, B:48:0x00db), top: B:148:0x00d1 }] */
    /* JADX WARN: Code duplicated, block: B:119:0x0281 A[Catch: all -> 0x0187, TryCatch #2 {all -> 0x0187, blocks: (B:102:0x023f, B:104:0x0248, B:113:0x026d, B:117:0x027d, B:119:0x0281, B:122:0x0287, B:125:0x028e, B:107:0x0252, B:108:0x0256, B:110:0x025c, B:81:0x01b6, B:85:0x01be, B:87:0x01d8, B:89:0x01df, B:98:0x0205, B:92:0x01e9, B:93:0x01ed, B:95:0x01f3, B:130:0x02a3, B:132:0x02a7, B:135:0x02ad, B:137:0x02b3, B:69:0x0177, B:61:0x0140, B:63:0x0146, B:65:0x0156, B:77:0x018a, B:51:0x00f8, B:55:0x0117, B:57:0x0125, B:60:0x0131, B:46:0x00d1, B:48:0x00db), top: B:148:0x00d1 }] */
    /* JADX WARN: Code duplicated, block: B:120:0x0284  */
    /* JADX WARN: Code duplicated, block: B:122:0x0287 A[Catch: all -> 0x0187, TryCatch #2 {all -> 0x0187, blocks: (B:102:0x023f, B:104:0x0248, B:113:0x026d, B:117:0x027d, B:119:0x0281, B:122:0x0287, B:125:0x028e, B:107:0x0252, B:108:0x0256, B:110:0x025c, B:81:0x01b6, B:85:0x01be, B:87:0x01d8, B:89:0x01df, B:98:0x0205, B:92:0x01e9, B:93:0x01ed, B:95:0x01f3, B:130:0x02a3, B:132:0x02a7, B:135:0x02ad, B:137:0x02b3, B:69:0x0177, B:61:0x0140, B:63:0x0146, B:65:0x0156, B:77:0x018a, B:51:0x00f8, B:55:0x0117, B:57:0x0125, B:60:0x0131, B:46:0x00d1, B:48:0x00db), top: B:148:0x00d1 }] */
    /* JADX WARN: Code duplicated, block: B:154:0x026c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:155:? A[LOOP:0: B:108:0x0256->B:155:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x0113  */
    /* JADX WARN: Code duplicated, block: B:55:0x0117 A[Catch: all -> 0x0187, TRY_ENTER, TryCatch #2 {all -> 0x0187, blocks: (B:102:0x023f, B:104:0x0248, B:113:0x026d, B:117:0x027d, B:119:0x0281, B:122:0x0287, B:125:0x028e, B:107:0x0252, B:108:0x0256, B:110:0x025c, B:81:0x01b6, B:85:0x01be, B:87:0x01d8, B:89:0x01df, B:98:0x0205, B:92:0x01e9, B:93:0x01ed, B:95:0x01f3, B:130:0x02a3, B:132:0x02a7, B:135:0x02ad, B:137:0x02b3, B:69:0x0177, B:61:0x0140, B:63:0x0146, B:65:0x0156, B:77:0x018a, B:51:0x00f8, B:55:0x0117, B:57:0x0125, B:60:0x0131, B:46:0x00d1, B:48:0x00db), top: B:148:0x00d1 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0146 A[Catch: all -> 0x0187, TryCatch #2 {all -> 0x0187, blocks: (B:102:0x023f, B:104:0x0248, B:113:0x026d, B:117:0x027d, B:119:0x0281, B:122:0x0287, B:125:0x028e, B:107:0x0252, B:108:0x0256, B:110:0x025c, B:81:0x01b6, B:85:0x01be, B:87:0x01d8, B:89:0x01df, B:98:0x0205, B:92:0x01e9, B:93:0x01ed, B:95:0x01f3, B:130:0x02a3, B:132:0x02a7, B:135:0x02ad, B:137:0x02b3, B:69:0x0177, B:61:0x0140, B:63:0x0146, B:65:0x0156, B:77:0x018a, B:51:0x00f8, B:55:0x0117, B:57:0x0125, B:60:0x0131, B:46:0x00d1, B:48:0x00db), top: B:148:0x00d1 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0156 A[Catch: all -> 0x0187, TryCatch #2 {all -> 0x0187, blocks: (B:102:0x023f, B:104:0x0248, B:113:0x026d, B:117:0x027d, B:119:0x0281, B:122:0x0287, B:125:0x028e, B:107:0x0252, B:108:0x0256, B:110:0x025c, B:81:0x01b6, B:85:0x01be, B:87:0x01d8, B:89:0x01df, B:98:0x0205, B:92:0x01e9, B:93:0x01ed, B:95:0x01f3, B:130:0x02a3, B:132:0x02a7, B:135:0x02ad, B:137:0x02b3, B:69:0x0177, B:61:0x0140, B:63:0x0146, B:65:0x0156, B:77:0x018a, B:51:0x00f8, B:55:0x0117, B:57:0x0125, B:60:0x0131, B:46:0x00d1, B:48:0x00db), top: B:148:0x00d1 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0170 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:68:0x0171  */
    /* JADX WARN: Code duplicated, block: B:71:0x017f  */
    /* JADX WARN: Code duplicated, block: B:73:0x0183  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:64:0x0154 -> B:74:0x0185). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x0171 -> B:69:0x0177). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object captureScreen(com.wangzan101.mika.capsule.CapsuleController r23, kotlin.coroutines.Continuation<? super com.wangzan101.mika.core.screen.user.CapturedScreen> r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 706
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.capsule.CapsuleInputOpsKt.captureScreen(com.wangzan101.mika.capsule.CapsuleController, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.capsule.CapsuleInputOpsKt$captureScreen$2, reason: invalid class name */
    /* JADX INFO: compiled from: CapsuleInputOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.capsule.CapsuleInputOpsKt$captureScreen$2", f = "CapsuleInputOps.kt", i = {}, l = {176}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CapsuleController $this_captureScreen;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(CapsuleController capsuleController, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$this_captureScreen = capsuleController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$this_captureScreen, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0 && i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            while (this.$this_captureScreen.getImeTop() != null) {
                this.label = 1;
                if (DelayKt.delay(30L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> Object captureScreen$hidden(OverlayWindow overlayWindow, Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super T> continuation) {
        return overlayWindow.getHeight() > 0 ? overlayWindow.hiddenWhile(function1, continuation) : function1.invoke(continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String captureScreen$lambda$5(CapsuleController capsuleController, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ConfirmationNotifier.INSTANCE.appLabel(capsuleController.getContext(), it);
    }

    public static final void startIn(CapsuleController capsuleController, String conversationId, String text) {
        CardView.Chat chat;
        Intrinsics.checkNotNullParameter(capsuleController, "<this>");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(text, "text");
        TaskService.INSTANCE.start(capsuleController.getContext(), text, (16 & 4) != 0 ? null : conversationId, (16 & 8) != 0 ? null : null, (16 & 16) != 0 ? null : null);
        capsuleController.setFollow$app_release(conversationId);
        CardView.Chat idle = capsuleController.getIdle();
        if (idle != null) {
            chat = new CardView.Chat(conversationId, null, null, Intrinsics.areEqual(idle.getTarget(), conversationId) ? idle.getTitle() : ScreenCopy.INSTANCE.plain(text), false, false, 54, null);
        } else {
            chat = null;
        }
        capsuleController.setIdle$app_release(chat);
    }
}
