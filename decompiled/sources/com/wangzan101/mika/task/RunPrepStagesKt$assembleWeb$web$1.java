package com.wangzan101.mika.task;

import android.graphics.Bitmap;
import android.util.DisplayMetrics;
import com.wangzan101.mika.cap.web.KeptOrigin;
import com.wangzan101.mika.cap.web.WebStack;
import com.wangzan101.mika.chat.ui.DrawerStylesKt;
import com.wangzan101.mika.core.cap.web.WebPort;
import com.wangzan101.mika.core.run.ResourceScope;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: RunPrepStages.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/cap/web/WebPort;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.RunPrepStagesKt$assembleWeb$web$1", f = "RunPrepStages.kt", i = {}, l = {128}, m = "invokeSuspend", n = {}, s = {})
final class RunPrepStagesKt$assembleWeb$web$1 extends SuspendLambda implements Function1<Continuation<? super WebPort>, Object> {
    final /* synthetic */ RunAssembly $dispatcher$delegate;
    final /* synthetic */ DisplayMetrics $metrics;
    final /* synthetic */ ResourceScope $resources;
    final /* synthetic */ CoroutineScope $side;
    final /* synthetic */ TaskRun $this_assembleWeb;
    final /* synthetic */ RunAssembly $webStack$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RunPrepStagesKt$assembleWeb$web$1(ResourceScope resourceScope, CoroutineScope coroutineScope, TaskRun taskRun, DisplayMetrics displayMetrics, RunAssembly runAssembly, RunAssembly runAssembly2, Continuation<? super RunPrepStagesKt$assembleWeb$web$1> continuation) {
        super(1, continuation);
        this.$resources = resourceScope;
        this.$side = coroutineScope;
        this.$this_assembleWeb = taskRun;
        this.$metrics = displayMetrics;
        this.$webStack$delegate = runAssembly;
        this.$dispatcher$delegate = runAssembly2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new RunPrepStagesKt$assembleWeb$web$1(this.$resources, this.$side, this.$this_assembleWeb, this.$metrics, this.$webStack$delegate, this.$dispatcher$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super WebPort> continuation) {
        return ((RunPrepStagesKt$assembleWeb$web$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = this.$resources.acquire(Dispatchers.getMain(), RunPrepStagesKt$assembleWeb$web$1$stack$1.INSTANCE, new RunPrepStagesKt$assembleWeb$web$1$stack$2(this.$this_assembleWeb, this.$metrics, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        WebStack webStack = (WebStack) obj;
        this.$webStack$delegate.setWebStack(webStack);
        final TaskRun taskRun = this.$this_assembleWeb;
        webStack.setKeepOrigin(new Function0() { // from class: com.wangzan101.mika.task.RunPrepStagesKt$assembleWeb$web$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RunPrepStagesKt$assembleWeb$web$1.invokeSuspend$lambda$0(taskRun);
            }
        });
        BuildersKt__Builders_commonKt.launch$default(this.$side, null, null, new AnonymousClass2(this.$this_assembleWeb, webStack, this.$dispatcher$delegate, null), 3, null);
        return webStack.getScreen();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.RunPrepStagesKt$assembleWeb$web$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: RunPrepStages.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.RunPrepStagesKt$assembleWeb$web$1$2", f = "RunPrepStages.kt", i = {0, 1, 1}, l = {DrawerStylesKt.MENU_OUT_MS, 150}, m = "invokeSuspend", n = {"last", "last", "show"}, s = {"L$0", "L$0", "L$1"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ RunAssembly $dispatcher$delegate;
        final /* synthetic */ WebStack $stack;
        final /* synthetic */ TaskRun $this_assembleWeb;
        Object L$0;
        Object L$1;
        int label;

        /* JADX INFO: renamed from: com.wangzan101.mika.task.RunPrepStagesKt$assembleWeb$web$1$2$WhenMappings */
        /* JADX INFO: compiled from: RunPrepStages.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[WebPreview.values().length];
                try {
                    iArr[WebPreview.Frames.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[WebPreview.Hidden.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[WebPreview.NoPage.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[WebPreview.Off.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(TaskRun taskRun, WebStack webStack, RunAssembly runAssembly, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$this_assembleWeb = taskRun;
            this.$stack = webStack;
            this.$dispatcher$delegate = runAssembly;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$this_assembleWeb, this.$stack, this.$dispatcher$delegate, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0041 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:16:0x004a  */
        /* JADX WARN: Code duplicated, block: B:17:0x004f  */
        /* JADX WARN: Code duplicated, block: B:20:0x0059  */
        /* JADX WARN: Code duplicated, block: B:23:0x006c  */
        /* JADX WARN: Code duplicated, block: B:26:0x008e  */
        /* JADX WARN: Code duplicated, block: B:30:0x0099  */
        /* JADX WARN: Code duplicated, block: B:33:0x00a8  */
        /* JADX WARN: Code duplicated, block: B:34:0x00aa  */
        /* JADX WARN: Code duplicated, block: B:41:0x00b7  */
        /* JADX WARN: Code duplicated, block: B:42:0x00c5  */
        /* JADX WARN: Code duplicated, block: B:44:0x00e3 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:45:0x00e4  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00ae -> B:50:0x00fb). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00e4 -> B:46:0x00e8). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:9:0x0024
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                Method dump skipped, instruction units count: 274
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.task.RunPrepStagesKt$assembleWeb$web$1.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.task.RunPrepStagesKt$assembleWeb$web$1$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: RunPrepStages.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.task.RunPrepStagesKt$assembleWeb$web$1$2$1", f = "RunPrepStages.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
            final /* synthetic */ WebStack $stack;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(WebStack webStack, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$stack = webStack;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$stack, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return this.$stack.getHost().latestFrame();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KeptOrigin invokeSuspend$lambda$0(TaskRun taskRun) {
        return new KeptOrigin(taskRun.getConversationId(), taskRun.getRunState().get_runId$app_release().getValue(), taskRun.getGoal());
    }
}
