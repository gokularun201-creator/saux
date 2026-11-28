package com.wangzan101.mika.capsule;

import android.os.SystemClock;
import android.util.Log;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.TransformOriginKt;
import com.wangzan101.mika.cap.phone.a11y.OverlayWindow;
import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.proactive.NoticeHintList;
import com.wangzan101.mika.task.TaskRun;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import com.wangzan101.mika.ui.theme.ThemeKt;
import com.wangzan101.mika.voicecall.VoiceCallTone;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.LongRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: CapsuleGestures.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\u0014\u0010\u0003\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\u0000\u001a\f\u0010\u0006\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0007\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\u0016\u0010\u0007\u001a\u00020\u0001*\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0000\u001a\f\u0010\n\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\u0014\u0010\u000b\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\f\u001a\u00020\rH\u0000\u001a\f\u0010\u000e\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u000f\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\u001b\u0010\u0010\u001a\u00020\u0011*\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u0017*\u00020\u00022\u0006\u0010\u0018\u001a\u00020\tH\u0000¨\u0006\u0019"}, d2 = {"tapCapsule", "", "Lcom/wangzan101/mika/capsule/CapsuleController;", "tap", "touch", "Lcom/wangzan101/mika/capsule/CapsuleController$Touch;", "expand", AbstractCircuitBreaker.PROPERTY_NAME, TerminalActivity.EXTRA_CONVERSATION, "", "outside", "freshChat", "fresh", "", "collapse", AppsAfterTask.KEY_CLOSED, "cardOrigin", "Landroidx/compose/ui/graphics/TransformOrigin;", "size", "Landroidx/compose/ui/geometry/Size;", "cardOrigin-d16Qtg0", "(Lcom/wangzan101/mika/capsule/CapsuleController;J)J", "runFor", "Lcom/wangzan101/mika/task/TaskRun;", "key", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CapsuleGesturesKt {

    /* JADX INFO: compiled from: CapsuleGestures.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DoubleTap.Tap.values().length];
            try {
                iArr[DoubleTap.Tap.Double.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DoubleTap.Tap.First.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final void tapCapsule(CapsuleController capsuleController) {
        Intrinsics.checkNotNullParameter(capsuleController, "<this>");
        CapsuleNote note$app_release = capsuleController.getNote$app_release();
        CapsuleTalkOpsKt.clearNote(capsuleController);
        if (note$app_release != null) {
            capsuleController.resetTaps$app_release();
            if (note$app_release.getOpensMika()) {
                open(capsuleController, null);
                return;
            }
            return;
        }
        CapsuleController.Touch capsuleTouch = capsuleController.getCapsuleTouch();
        capsuleController.setCapsuleTouch$app_release(null);
        Long lValueOf = capsuleTouch != null ? Long.valueOf(SystemClock.uptimeMillis() - capsuleTouch.getAt()) : null;
        if (capsuleTouch == null || lValueOf == null || !new LongRange(0L, capsuleController.getTaps().getTimeoutMs()).contains(lValueOf.longValue())) {
            capsuleController.resetTaps$app_release();
            expand(capsuleController);
        } else {
            tap(capsuleController, capsuleTouch);
        }
    }

    public static final void tap(CapsuleController capsuleController, CapsuleController.Touch touch) {
        Intrinsics.checkNotNullParameter(capsuleController, "<this>");
        Intrinsics.checkNotNullParameter(touch, "touch");
        if (capsuleController.getCapturing()) {
            return;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[capsuleController.getTaps().tap(touch.getAt(), touch.getX(), touch.getY(), touch.getSource()).ordinal()];
        if (i == 1) {
            Job tapJob = capsuleController.getTapJob();
            if (tapJob != null) {
                Job.DefaultImpls.cancel$default(tapJob, (CancellationException) null, 1, (Object) null);
            }
            CapsuleInputOpsKt.previewScreen(capsuleController);
            return;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        Job tapJob2 = capsuleController.getTapJob();
        if (tapJob2 != null) {
            Job.DefaultImpls.cancel$default(tapJob2, (CancellationException) null, 1, (Object) null);
        }
        capsuleController.setTapJob$app_release(BuildersKt__Builders_commonKt.launch$default(capsuleController.getScope(), null, null, new C11711(capsuleController, null), 3, null));
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.capsule.CapsuleGesturesKt$tap$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CapsuleGestures.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.capsule.CapsuleGesturesKt$tap$1", f = "CapsuleGestures.kt", i = {}, l = {50}, m = "invokeSuspend", n = {}, s = {})
    static final class C11711 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CapsuleController $this_tap;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11711(CapsuleController capsuleController, Continuation<? super C11711> continuation) {
            super(2, continuation);
            this.$this_tap = capsuleController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11711(this.$this_tap, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11711) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(this.$this_tap.getTaps().getTimeoutMs(), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (this.$this_tap.getTaps().settle(SystemClock.uptimeMillis())) {
                CapsuleGesturesKt.expand(this.$this_tap);
            }
            return Unit.INSTANCE;
        }
    }

    public static final void expand(CapsuleController capsuleController) {
        Intrinsics.checkNotNullParameter(capsuleController, "<this>");
        CapsuleView.Shown view$app_release = capsuleController.getView$app_release();
        if (view$app_release == null) {
            return;
        }
        if (view$app_release.getKind() == CapsuleKind.Notice) {
            BuildersKt__Builders_commonKt.launch$default(capsuleController.getScope(), null, null, new AnonymousClass1(capsuleController, null), 3, null);
        } else {
            if (view$app_release.getKind() == CapsuleKind.Idle) {
                CapsuleThreadOpsKt.openIdle(capsuleController);
                return;
            }
            open(capsuleController);
            CapsuleRenderKt.refresh(capsuleController);
            BuildersKt__Builders_commonKt.launch$default(capsuleController.getScope(), null, null, new AnonymousClass2(capsuleController, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.capsule.CapsuleGesturesKt$expand$1, reason: invalid class name */
    /* JADX INFO: compiled from: CapsuleGestures.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.capsule.CapsuleGesturesKt$expand$1", f = "CapsuleGestures.kt", i = {}, l = {64, VoiceCallTone.TONE_MS}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CapsuleController $this_expand;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(CapsuleController capsuleController, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$this_expand = capsuleController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$this_expand, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CapsuleController capsuleController;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (NoticeHintList.INSTANCE.openTalk(this.$this_expand.getContext(), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    capsuleController = (CapsuleController) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                capsuleController.setIdle$app_release((CardView.Chat) obj);
                CapsuleGesturesKt.open(this.$this_expand);
                CapsuleRenderKt.refresh(this.$this_expand);
                return Unit.INSTANCE;
            }
            CapsuleController capsuleController2 = this.$this_expand;
            this.L$0 = capsuleController2;
            this.label = 2;
            Object objLoadIdle = CapsuleThreadOpsKt.loadIdle(capsuleController2, this);
            if (objLoadIdle == coroutine_suspended) {
                return coroutine_suspended;
            }
            capsuleController = capsuleController2;
            obj = objLoadIdle;
            capsuleController.setIdle$app_release((CardView.Chat) obj);
            CapsuleGesturesKt.open(this.$this_expand);
            CapsuleRenderKt.refresh(this.$this_expand);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.capsule.CapsuleGesturesKt$expand$2, reason: invalid class name */
    /* JADX INFO: compiled from: CapsuleGestures.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.capsule.CapsuleGesturesKt$expand$2", f = "CapsuleGestures.kt", i = {}, l = {78}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CapsuleController $this_expand;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(CapsuleController capsuleController, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$this_expand = capsuleController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$this_expand, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = CapsuleThreadOpsKt.loadIdle(this.$this_expand, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            CardView.Chat chat = (CardView.Chat) obj;
            if (!Intrinsics.areEqual(chat, this.$this_expand.getIdle())) {
                this.$this_expand.setIdle$app_release(chat);
                CapsuleRenderKt.refresh(this.$this_expand);
            }
            return Unit.INSTANCE;
        }
    }

    public static final void open(CapsuleController capsuleController) {
        Intrinsics.checkNotNullParameter(capsuleController, "<this>");
        if (!capsuleController.getExpanded()) {
            int placedY = capsuleController.getPlacedY();
            OverlayWindow window = capsuleController.getWindow();
            capsuleController.setAnchorY$app_release(placedY + ((window != null ? window.getHeight() : 0) / 2));
        }
        capsuleController.setExpanded$app_release(true);
        capsuleController.setClosing$app_release(false);
        CapsuleRenderKt.syncWindowVisibility(capsuleController);
    }

    public static final void open(CapsuleController capsuleController, String str) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(capsuleController, "<this>");
        try {
            Result.Companion companion = Result.INSTANCE;
            capsuleController.getContext().startActivity(TaskService.INSTANCE.openAppIntent$app_release(capsuleController.getContext(), str));
            objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
        if (thM9752exceptionOrNullimpl != null) {
            Log.w(CapsuleController.TAG, "could not open Mika from capsule", thM9752exceptionOrNullimpl);
        }
    }

    public static final void outside(CapsuleController capsuleController) {
        Intrinsics.checkNotNullParameter(capsuleController, "<this>");
        if (capsuleController.getZoomed$app_release()) {
            CapsuleInputOpsKt.zoom(capsuleController, false);
        } else if (capsuleController.getExpanded()) {
            collapse(capsuleController);
        }
    }

    public static final void freshChat(CapsuleController capsuleController, boolean z) {
        Intrinsics.checkNotNullParameter(capsuleController, "<this>");
        CardView.Chat idle = capsuleController.getIdle();
        capsuleController.setIdle$app_release(idle != null ? CardView.Chat.copy$default(idle, null, null, null, null, z, false, 47, null) : null);
        CapsuleRenderKt.refresh(capsuleController);
    }

    public static final void collapse(CapsuleController capsuleController) {
        Intrinsics.checkNotNullParameter(capsuleController, "<this>");
        if (capsuleController.getExpanded()) {
            CapsuleInputOpsKt.closeInput(capsuleController);
            if (capsuleController.getClosing$app_release()) {
                return;
            }
            if (ThemeKt.animationsOff(capsuleController.getContext()) || capsuleController.getCard$app_release() == null) {
                CapsuleRenderKt.resetCard(capsuleController);
                CapsuleRenderKt.refresh(capsuleController);
            } else {
                capsuleController.setClosing$app_release(true);
                CapsuleRenderKt.syncWindowVisibility(capsuleController);
            }
        }
    }

    public static final void closed(CapsuleController capsuleController) {
        Intrinsics.checkNotNullParameter(capsuleController, "<this>");
        if (capsuleController.getClosing$app_release()) {
            CapsuleRenderKt.resetCard(capsuleController);
            CapsuleRenderKt.refresh(capsuleController);
        }
    }

    /* JADX INFO: renamed from: cardOrigin-d16Qtg0, reason: not valid java name */
    public static final long m7167cardOrigind16Qtg0(CapsuleController cardOrigin, long j) {
        Intrinsics.checkNotNullParameter(cardOrigin, "$this$cardOrigin");
        return TransformOriginKt.TransformOrigin(cardOrigin.getDock$app_release().getSide() == DockSide.Right ? 1.0f : 0.0f, Size.m3667getHeightimpl(j) > 0.0f ? RangesKt.coerceIn((cardOrigin.getAnchorY() - cardOrigin.getCardTop$app_release()) / Size.m3667getHeightimpl(j), 0.0f, 1.0f) : 0.0f);
    }

    public static final TaskRun runFor(CapsuleController capsuleController, String key) {
        Object next;
        Intrinsics.checkNotNullParameter(capsuleController, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Iterator<T> it = capsuleController.getTasks().getRuns().getValue().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.areEqual(((TaskRun) next).getKey(), key)) {
                return (TaskRun) next;
            }
        }
        next = null;
        return (TaskRun) next;
    }
}
