package com.wangzan101.mika.capsule;

import android.content.Context;
import com.wangzan101.mika.MikaApp;
import com.wangzan101.mika.R;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.voice.HoldToTalk;
import com.wangzan101.mika.voice.SpeechChoice;
import com.wangzan101.mika.voice.SpeechFailure;
import com.wangzan101.mika.voice.ui.VoiceCopy;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: CapsuleTalkOps.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0003\u001a\u00020\u0004*\u00020\u0002H\u0000\u001a\u0014\u0010\u0005\u001a\u00020\u0004*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0001H\u0000\u001a\u001c\u0010\u0007\u001a\u00020\u0004*\u00020\u00022\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0000\u001a\u0014\u0010\f\u001a\u00020\u0004*\u00020\u00022\u0006\u0010\r\u001a\u00020\u000eH\u0000\u001a\u0014\u0010\u000f\u001a\u00020\u0004*\u00020\u00022\u0006\u0010\r\u001a\u00020\u000eH\u0000\u001a,\u0010\u0010\u001a\u00020\u0004*\u00020\u00022\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u0015H\u0000\u001a\f\u0010\u0016\u001a\u00020\u0004*\u00020\u0002H\u0000¨\u0006\u0017"}, d2 = {"canTalk", "", "Lcom/wangzan101/mika/capsule/CapsuleController;", "toggleTalk", "", "beginTalk", "byTouch", "spoken", "drop", "Lcom/wangzan101/mika/capsule/CapsuleVoice$Drop;", "state", "Lcom/wangzan101/mika/voice/HoldToTalk$State;", "sendSpoken", "text", "", "editSpoken", "showNote", "kind", "Lcom/wangzan101/mika/capsule/CapsuleKind;", "opensMika", "ms", "", "clearNote", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CapsuleTalkOpsKt {
    public static final boolean canTalk(CapsuleController capsuleController) {
        Intrinsics.checkNotNullParameter(capsuleController, "<this>");
        if (capsuleController.getPanelWindow() != null && !CapsuleLayoutKt.isBar(capsuleController) && !capsuleController.getEdgeHidden$app_release()) {
            Context applicationContext = capsuleController.getContext().getApplicationContext();
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
            if (!Intrinsics.areEqual(((MikaApp) applicationContext).getSpeech().getChoice().getValue(), SpeechChoice.Off.INSTANCE)) {
                return true;
            }
        }
        return false;
    }

    public static final void toggleTalk(CapsuleController capsuleController) {
        Intrinsics.checkNotNullParameter(capsuleController, "<this>");
        if (!capsuleController.getTalk().getActive() || capsuleController.getTalk().getByTouch() || capsuleController.getTalk().getReleased()) {
            beginTalk(capsuleController, false);
        } else {
            capsuleController.getTalk().finish(CapsuleVoice.Drop.Send);
        }
    }

    public static final void beginTalk(CapsuleController capsuleController, boolean z) {
        Intrinsics.checkNotNullParameter(capsuleController, "<this>");
        CapsuleView.Shown view$app_release = capsuleController.getView$app_release();
        if (view$app_release == null || capsuleController.getCapturing()) {
            return;
        }
        if ((!capsuleController.getTalk().getActive() || capsuleController.getTalk().getReleased()) && canTalk(capsuleController)) {
            capsuleController.resetTaps$app_release();
            CapsuleThreadOpsKt.wake(capsuleController);
            clearNote(capsuleController);
            Deferred<CardView.Chat> deferredAsync$default = (view$app_release.getKind() == CapsuleKind.Idle || view$app_release.getKind() == CapsuleKind.Notice) ? BuildersKt__Builders_commonKt.async$default(capsuleController.getScope(), null, null, new CapsuleTalkOpsKt$beginTalk$loading$1(capsuleController, null), 3, null) : null;
            CapsuleTalk.Begin begin = capsuleController.getTalk().begin(CapsuleVoice.INSTANCE.title(CapsuleCards.of$default(CapsuleCards.INSTANCE, capsuleController.getModel().cardRuns(), capsuleController.getFollow(), capsuleController.getIdle(), null, 8, null)), z);
            if (Intrinsics.areEqual(begin, CapsuleTalk.Begin.Started.INSTANCE)) {
                Deferred<CardView.Chat> talkIdle$app_release = capsuleController.getTalkIdle$app_release();
                if (talkIdle$app_release != null) {
                    Job.DefaultImpls.cancel$default((Job) talkIdle$app_release, (CancellationException) null, 1, (Object) null);
                }
                capsuleController.setTalkIdle$app_release(deferredAsync$default);
                if (deferredAsync$default != null) {
                    BuildersKt__Builders_commonKt.launch$default(capsuleController.getScope(), null, null, new CapsuleTalkOpsKt$beginTalk$1$1(deferredAsync$default, capsuleController, null), 3, null);
                    return;
                }
                return;
            }
            if (Intrinsics.areEqual(begin, CapsuleTalk.Begin.NoPermission.INSTANCE)) {
                if (deferredAsync$default != null) {
                    Job.DefaultImpls.cancel$default((Job) deferredAsync$default, (CancellationException) null, 1, (Object) null);
                }
                showNote(capsuleController, UiTextKt.tr(R.string.capsule_voice_need_mic, new Object[0]), CapsuleKind.Failed, true, CapsuleController.NOTE_LONG_MS);
            } else {
                if (!(begin instanceof CapsuleTalk.Begin.Unavailable)) {
                    throw new NoWhenBranchMatchedException();
                }
                if (deferredAsync$default != null) {
                    Job.DefaultImpls.cancel$default((Job) deferredAsync$default, (CancellationException) null, 1, (Object) null);
                }
                showNote(capsuleController, UiTextKt.tr(R.string.capsule_voice_not_ready, new Object[0]), CapsuleKind.Failed, true, CapsuleController.NOTE_LONG_MS);
            }
        }
    }

    public static final void spoken(CapsuleController capsuleController, CapsuleVoice.Drop drop, HoldToTalk.State state) {
        Intrinsics.checkNotNullParameter(capsuleController, "<this>");
        Intrinsics.checkNotNullParameter(drop, "drop");
        Intrinsics.checkNotNullParameter(state, "state");
        Deferred<CardView.Chat> talkIdle$app_release = capsuleController.getTalkIdle$app_release();
        capsuleController.setTalkIdle$app_release(null);
        if (state instanceof HoldToTalk.State.Done) {
            BuildersKt__Builders_commonKt.launch$default(capsuleController.getScope(), null, null, new C11761(talkIdle$app_release, drop, capsuleController, state, null), 3, null);
            return;
        }
        if (!(state instanceof HoldToTalk.State.Problem)) {
            if (talkIdle$app_release != null) {
                Job.DefaultImpls.cancel$default((Job) talkIdle$app_release, (CancellationException) null, 1, (Object) null);
                return;
            }
            return;
        }
        if (talkIdle$app_release != null) {
            Job.DefaultImpls.cancel$default((Job) talkIdle$app_release, (CancellationException) null, 1, (Object) null);
        }
        SpeechFailure why = ((HoldToTalk.State.Problem) state).getWhy();
        if (why == null) {
            showNote(capsuleController, VoiceCopy.INSTANCE.getNO_MATCH(), CapsuleKind.Failed, false, 2000L);
            return;
        }
        if (Intrinsics.areEqual(why, SpeechFailure.NoPermission.INSTANCE)) {
            showNote(capsuleController, UiTextKt.tr(R.string.capsule_voice_need_mic, new Object[0]), CapsuleKind.Failed, true, CapsuleController.NOTE_LONG_MS);
            return;
        }
        if (why instanceof SpeechFailure.ServiceNoPermission) {
            showNote(capsuleController, UiTextKt.tr(R.string.capsule_voice_service_need_mic, new Object[0]), CapsuleKind.Failed, true, CapsuleController.NOTE_LONG_MS);
        } else if (why instanceof SpeechFailure.Unavailable) {
            showNote(capsuleController, UiTextKt.tr(R.string.capsule_voice_not_ready, new Object[0]), CapsuleKind.Failed, true, CapsuleController.NOTE_LONG_MS);
        } else {
            showNote(capsuleController, VoiceCopy.INSTANCE.failure(why), CapsuleKind.Failed, false, CapsuleController.NOTE_LONG_MS);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.capsule.CapsuleTalkOpsKt$spoken$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CapsuleTalkOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.capsule.CapsuleTalkOpsKt$spoken$1", f = "CapsuleTalkOps.kt", i = {}, l = {70}, m = "invokeSuspend", n = {}, s = {})
    static final class C11761 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CapsuleVoice.Drop $drop;
        final /* synthetic */ Deferred<CardView.Chat> $idleJob;
        final /* synthetic */ HoldToTalk.State $state;
        final /* synthetic */ CapsuleController $this_spoken;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11761(Deferred<CardView.Chat> deferred, CapsuleVoice.Drop drop, CapsuleController capsuleController, HoldToTalk.State state, Continuation<? super C11761> continuation) {
            super(2, continuation);
            this.$idleJob = deferred;
            this.$drop = drop;
            this.$this_spoken = capsuleController;
            this.$state = state;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11761(this.$idleJob, this.$drop, this.$this_spoken, this.$state, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11761) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x003b  */
        /* JADX WARN: Code duplicated, block: B:18:0x0049  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CapsuleController capsuleController;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Deferred<CardView.Chat> deferred = this.$idleJob;
                if (deferred != null) {
                    CapsuleController capsuleController2 = this.$this_spoken;
                    this.L$0 = capsuleController2;
                    this.label = 1;
                    obj = deferred.await(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    capsuleController = capsuleController2;
                }
                if (this.$drop == CapsuleVoice.Drop.Edit) {
                    CapsuleTalkOpsKt.editSpoken(this.$this_spoken, ((HoldToTalk.State.Done) this.$state).getText());
                } else {
                    CapsuleTalkOpsKt.sendSpoken(this.$this_spoken, ((HoldToTalk.State.Done) this.$state).getText());
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            capsuleController = (CapsuleController) this.L$0;
            ResultKt.throwOnFailure(obj);
            capsuleController.setIdle$app_release((CardView.Chat) obj);
            if (this.$drop == CapsuleVoice.Drop.Edit) {
                CapsuleTalkOpsKt.editSpoken(this.$this_spoken, ((HoldToTalk.State.Done) this.$state).getText());
            } else {
                CapsuleTalkOpsKt.sendSpoken(this.$this_spoken, ((HoldToTalk.State.Done) this.$state).getText());
            }
            return Unit.INSTANCE;
        }
    }

    public static final void sendSpoken(CapsuleController capsuleController, String text) {
        CardInput cardInputInput;
        Intrinsics.checkNotNullParameter(capsuleController, "<this>");
        Intrinsics.checkNotNullParameter(text, "text");
        CardView cardViewOf$default = CapsuleCards.of$default(CapsuleCards.INSTANCE, capsuleController.getModel().cardRuns(), capsuleController.getFollow(), capsuleController.getIdle(), null, 8, null);
        CardInputKind kind = (cardViewOf$default == null || (cardInputInput = CapsuleCards.INSTANCE.input(cardViewOf$default)) == null) ? null : cardInputInput.getKind();
        if (cardViewOf$default == null || kind == null) {
            CapsuleGesturesKt.open(capsuleController);
            capsuleController.setInputUi$app_release(capsuleController.getInputUi$app_release().withSpoken(text));
            CapsuleRenderKt.refresh(capsuleController);
        } else {
            CapsuleInputOpsKt.submit(capsuleController, cardViewOf$default, kind, text, CapsuleCards.INSTANCE.conversationOf(cardViewOf$default), capsuleController.getInputUi$app_release().getFollowUpMode());
            showNote(capsuleController, CapsuleVoice.INSTANCE.sent(kind, text), CapsuleKind.Done, false, 1500L);
            CapsuleRenderKt.refresh(capsuleController);
        }
    }

    public static final void editSpoken(CapsuleController capsuleController, String text) {
        Intrinsics.checkNotNullParameter(capsuleController, "<this>");
        Intrinsics.checkNotNullParameter(text, "text");
        CapsuleGesturesKt.open(capsuleController);
        capsuleController.setInputUi$app_release(capsuleController.getInputUi$app_release().withSpoken(text));
        CapsuleRenderKt.refresh(capsuleController);
        CardView card$app_release = capsuleController.getCard$app_release();
        if ((card$app_release != null ? CapsuleCards.INSTANCE.input(card$app_release) : null) != null) {
            CapsuleInputOpsKt.openInput(capsuleController);
        }
    }

    public static final void showNote(CapsuleController capsuleController, String text, CapsuleKind kind, boolean z, long j) {
        Intrinsics.checkNotNullParameter(capsuleController, "<this>");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(kind, "kind");
        capsuleController.resetTaps$app_release();
        capsuleController.setNoteCount$app_release(capsuleController.getNoteCount() + 1);
        capsuleController.setNote$app_release(new CapsuleNote(text, kind, z, capsuleController.getNoteCount()));
        CapsuleThreadOpsKt.wake(capsuleController);
        Job noteJob = capsuleController.getNoteJob();
        if (noteJob != null) {
            Job.DefaultImpls.cancel$default(noteJob, (CancellationException) null, 1, (Object) null);
        }
        capsuleController.setNoteJob$app_release(BuildersKt__Builders_commonKt.launch$default(capsuleController.getScope(), null, null, new AnonymousClass1(j, capsuleController, null), 3, null));
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.capsule.CapsuleTalkOpsKt$showNote$1, reason: invalid class name */
    /* JADX INFO: compiled from: CapsuleTalkOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.capsule.CapsuleTalkOpsKt$showNote$1", f = "CapsuleTalkOps.kt", i = {}, l = {121}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $ms;
        final /* synthetic */ CapsuleController $this_showNote;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(long j, CapsuleController capsuleController, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$ms = j;
            this.$this_showNote = capsuleController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$ms, this.$this_showNote, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(this.$ms, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.$this_showNote.setNote$app_release(null);
            CapsuleThreadOpsKt.fade(this.$this_showNote);
            return Unit.INSTANCE;
        }
    }

    public static final void clearNote(CapsuleController capsuleController) {
        Intrinsics.checkNotNullParameter(capsuleController, "<this>");
        Job noteJob = capsuleController.getNoteJob();
        if (noteJob != null) {
            Job.DefaultImpls.cancel$default(noteJob, (CancellationException) null, 1, (Object) null);
        }
        capsuleController.setNote$app_release(null);
    }
}
