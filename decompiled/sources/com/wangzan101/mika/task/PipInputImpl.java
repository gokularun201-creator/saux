package com.wangzan101.mika.task;

import com.wangzan101.mika.cap.phone.display.AgentDisplay;
import com.wangzan101.mika.cap.phone.display.PipInput;
import com.wangzan101.mika.shell.IMikaShell;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: PhoneRuntime.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010\rJ0\u0010\u000e\u001a\u00020\t2\u0018\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u00110\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0096@¢\u0006\u0002\u0010\u0014J\u000e\u0010\u0015\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/task/PipInputImpl;", "Lcom/wangzan101/mika/cap/phone/display/PipInput;", "shell", "Lcom/wangzan101/mika/shell/IMikaShell;", "display", "Lcom/wangzan101/mika/cap/phone/display/AgentDisplay;", "<init>", "(Lcom/wangzan101/mika/shell/IMikaShell;Lcom/wangzan101/mika/cap/phone/display/AgentDisplay;)V", "tap", "", "fx", "", "fy", "(FFLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "swipe", "points", "", "Lkotlin/Pair;", "durationMs", "", "(Ljava/util/List;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "back", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PipInputImpl implements PipInput {
    public static final int $stable = 8;
    private final AgentDisplay display;
    private final IMikaShell shell;

    public PipInputImpl(IMikaShell shell, AgentDisplay display) {
        Intrinsics.checkNotNullParameter(shell, "shell");
        Intrinsics.checkNotNullParameter(display, "display");
        this.shell = shell;
        this.display = display;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.PipInputImpl$tap$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PhoneRuntime.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.PipInputImpl$tap$2", f = "PhoneRuntime.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C17062 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends Boolean>>, Object> {
        final /* synthetic */ float $fx;
        final /* synthetic */ float $fy;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17062(float f, float f2, Continuation<? super C17062> continuation) {
            super(2, continuation);
            this.$fx = f;
            this.$fy = f2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C17062 c17062 = PipInputImpl.this.new C17062(this.$fx, this.$fy, continuation);
            c17062.L$0 = obj;
            return c17062;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends Boolean>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Result<Boolean>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<Boolean>> continuation) {
            return ((C17062) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM9749constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            PipInputImpl pipInputImpl = PipInputImpl.this;
            float f = this.$fx;
            float f2 = this.$fy;
            try {
                Result.Companion companion = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(Boxing.boxBoolean(pipInputImpl.shell.injectTap(pipInputImpl.display.getDisplayId(), (int) (f * pipInputImpl.display.getWidth()), (int) (f2 * pipInputImpl.display.getHeight()))));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            return Result.m9748boximpl(objM9749constructorimpl);
        }
    }

    @Override // com.wangzan101.mika.cap.phone.display.PipInput
    public Object tap(float f, float f2, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C17062(f, f2, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    @Override // com.wangzan101.mika.cap.phone.display.PipInput
    public Object swipe(List<Pair<Float, Float>> list, long j, Continuation<? super Unit> continuation) {
        Object objTap;
        if (list.size() < 2) {
            return (list.size() == 1 && (objTap = tap(list.get(0).getFirst().floatValue(), list.get(0).getSecond().floatValue(), continuation)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objTap : Unit.INSTANCE;
        }
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C17052(list, this, j, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.PipInputImpl$swipe$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PhoneRuntime.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.PipInputImpl$swipe$2", f = "PhoneRuntime.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C17052 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends Boolean>>, Object> {
        final /* synthetic */ long $durationMs;
        final /* synthetic */ List<Pair<Float, Float>> $points;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ PipInputImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17052(List<Pair<Float, Float>> list, PipInputImpl pipInputImpl, long j, Continuation<? super C17052> continuation) {
            super(2, continuation);
            this.$points = list;
            this.this$0 = pipInputImpl;
            this.$durationMs = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C17052 c17052 = new C17052(this.$points, this.this$0, this.$durationMs, continuation);
            c17052.L$0 = obj;
            return c17052;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends Boolean>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Result<Boolean>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<Boolean>> continuation) {
            return ((C17052) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM9749constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            int size = this.$points.size();
            PipInputImpl pipInputImpl = this.this$0;
            List<Pair<Float, Float>> list = this.$points;
            long j = this.$durationMs;
            try {
                Result.Companion companion = Result.INSTANCE;
                IMikaShell iMikaShell = pipInputImpl.shell;
                int displayId = pipInputImpl.display.getDisplayId();
                int[] iArr = new int[size];
                for (int i = 0; i < size; i++) {
                    iArr[i] = (int) (list.get(i).getFirst().floatValue() * pipInputImpl.display.getWidth());
                }
                int[] iArr2 = new int[size];
                for (int i2 = 0; i2 < size; i2++) {
                    iArr2[i2] = (int) (list.get(i2).getSecond().floatValue() * pipInputImpl.display.getHeight());
                }
                long[] jArr = new long[size];
                for (int i3 = 0; i3 < size; i3++) {
                    jArr[i3] = (((long) i3) * j) / ((long) (size - 1));
                }
                objM9749constructorimpl = Result.m9749constructorimpl(Boxing.boxBoolean(iMikaShell.injectStroke(displayId, iArr, iArr2, jArr)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            return Result.m9748boximpl(objM9749constructorimpl);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.PipInputImpl$back$2, reason: invalid class name */
    /* JADX INFO: compiled from: PhoneRuntime.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.PipInputImpl$back$2", f = "PhoneRuntime.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends Boolean>>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = PipInputImpl.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends Boolean>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Result<Boolean>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<Boolean>> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM9749constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            PipInputImpl pipInputImpl = PipInputImpl.this;
            try {
                Result.Companion companion = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(Boxing.boxBoolean(pipInputImpl.shell.injectKey(pipInputImpl.display.getDisplayId(), 4)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            return Result.m9748boximpl(objM9749constructorimpl);
        }
    }

    @Override // com.wangzan101.mika.cap.phone.display.PipInput
    public Object back(Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }
}
